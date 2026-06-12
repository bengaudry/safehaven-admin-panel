import type {Route} from "./+types/index";
import {InsuranceProductService} from "~/services/InsuranceProductService";
import type {InsuranceProduct} from "~/types/InsuranceProduct";
import {PageWrapper} from "~/components/PageWrapper";
import {InsuranceProductCard} from "~/components/InsuranceProductCard";
import {Button} from "~/components/ui/button";
import {NavLink} from "react-router";

export function meta({}: Route.MetaArgs) {
    return [
        {title: "Safehaven Admin - Insurance products"},
    ];
}

export async function loader({params}: Route.LoaderArgs): Promise<{ data: InsuranceProduct[], error: null } | {
    data: null,
    error: string
}> {
    try {
        const products = await InsuranceProductService.getAllInsuranceProducts();
        return {data: products, error: null};
    } catch (error) {
        return {data: null, error: "Could not fetch insurance products. Try to refresh the page."};
    }
}

export default function Index({loaderData}: Route.ComponentProps) {
    const {error, data} = loaderData;

    if (error !== null) {
        return <p>{error}</p>
    }

    return (<PageWrapper title="Insurance products">
        {data.length === 0 && <p className="text-neutral-500">No insurance products yet. Create one below.</p>}
        <Button size="lg" className="w-full mt-4" asChild>
            <NavLink to={"/products/new"}>
                Create a new Insurance Product
            </NavLink>
        </Button>
        <ul className="flex flex-col gap-4 mt-6">
            {data.map((product) => (
                <li key={product.id}>
                    <InsuranceProductCard product={product}/>
                </li>
            ))}
        </ul>
    </PageWrapper>);
}
