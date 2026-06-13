import {EllipsisVerticalIcon} from "lucide-react"
import type {Route} from "+types/routes/products/+types";
import type {InsuranceProduct} from "~/types/InsuranceProduct";
import {InsuranceProductService} from "~/services/InsuranceProductService";
import {PageWrapper} from "~/components/PageWrapper";
import {
    DropdownMenu,
    DropdownMenuContent,
    DropdownMenuItem,
    DropdownMenuTrigger,
} from "~/components/ui/dropdown-menu"
import {NavLink, useNavigate} from "react-router";
import {Button} from "~/components/ui/button";
import {CoverCard} from "~/components/CoverCard";
import {useState} from "react";
import {Badge} from "~/components/ui/badge";
import {BackButton} from "~/components/BackButton";

export function meta({}: Route.MetaArgs) {
    return [
        {title: "Safehaven Admin - Insurance product"},
    ];
}

export async function loader({params}: Route.LoaderArgs): Promise<{ data: InsuranceProduct, error: null } | {
    data: null,
    error: string
}> {
    try {
        const product = await InsuranceProductService.getInsuranceProductById(parseInt(params.id));
        return {data: product, error: null};
    } catch (error) {
        return {data: null, error: "Could not fetch insurance product details. Try to refresh the page."};
    }
}

export default function Index({loaderData}: Route.ComponentProps) {
    const {error, data} = loaderData;

    const [product, setProduct] = useState<InsuranceProduct>(data as InsuranceProduct);

    const navigate = useNavigate();

    if (error !== null) {
        return <p>{error}</p>
    }

    const handleToggleProductActivityStatus = async () => {
        const prevActiveStatus = product.active
        try {
            setProduct((p) => ({...p, active: !p.active}));
            await InsuranceProductService.editProduct(product.id, {active: !product.active});
        } catch (error) {
            alert("Error occurred while changing product activity status");
            setProduct((p) => ({...p, active: prevActiveStatus}))
        }
    }

    const handleDeleteProduct = async () => {
        try {
            if (confirm("Are you sure you want to delete this product?")) {
                await InsuranceProductService.deleteProduct(product.id);
                navigate("/");
            }
        } catch (error) {
            alert("Error occurred while deleting product");
        }
    }

    return (<PageWrapper title={`${product.name} - ${product.basePremium}€`}
                         Before={<BackButton to="/" label="Back to products"/>}>
            <p className="text-neutral-500 mb-3">{product.description || "No description"}</p>

            <div className="flex items-center justify-between">
                <div className="flex flex-row items-center gap-2">
                    {product.active ? <Badge className="bg-green-200 text-green-700" color="success">Active</Badge> :
                        <Badge className="bg-orange-200 text-orange-700">Inactive</Badge>}                    &middot;
                    <Badge variant="outline">{product.type}</Badge>
                    &middot;
                    <span>{product.creationDatetime.toLocaleDateString()}</span>
                </div>

                <DropdownMenu>
                    <DropdownMenuTrigger asChild>
                        <Button variant="outline"><EllipsisVerticalIcon/></Button>
                    </DropdownMenuTrigger>
                    <DropdownMenuContent>
                        <DropdownMenuItem
                            onClick={handleToggleProductActivityStatus}>{product.active ? "Deactivate" : "Activate"}</DropdownMenuItem>
                        <DropdownMenuItem onClick={() =>
                            navigate(`/products/${product.id}/edit`)
                        }>Edit</DropdownMenuItem>
                        <DropdownMenuItem variant="destructive" onClick={handleDeleteProduct}>Delete</DropdownMenuItem>
                    </DropdownMenuContent>
                </DropdownMenu>
            </div>

            <h2 className="text-2xl font-bold mt-8 mb-3">Covers</h2>
            <ul className="flex flex-col gap-4">
                {product.covers.map((cover) => (
                    <CoverCard key={cover.id} cover={cover} productId={product.id}/>
                ))}
            </ul>
            {product.covers.length === 0 &&
                <p className="text-neutral-500">No covers for this insurance product yet.</p>}

            <Button asChild size="lg" className="mt-6 w-full">
                <NavLink to={`/products/${product.id}/covers/new`}>
                    Add new cover
                </NavLink>
            </Button>
        </PageWrapper>
    );
}
