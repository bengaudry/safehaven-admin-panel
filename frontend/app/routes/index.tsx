import type {Route} from "./+types/index";
import {InsuranceProductService} from "~/services/InsuranceProductService";
import type {InsuranceProduct} from "~/types/InsuranceProduct";
import {NavLink} from "react-router";
import {PageWrapper} from "~/components/PageWrapper";
import {InsuranceProductCard} from "~/components/InsuranceProductCard";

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
        <ul className="flex flex-col gap-4">
            {data.map((product) => (
                <li>
                    <InsuranceProductCard product={product} />
                </li>
            ))}
        </ul>
    </PageWrapper>);
}
