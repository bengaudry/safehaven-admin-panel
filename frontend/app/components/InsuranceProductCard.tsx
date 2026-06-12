import type {InsuranceProduct} from "~/types/InsuranceProduct";
import {NavLink} from "react-router";
import {Pill} from "~/components/Pill";

export function InsuranceProductCard({product}: { product: InsuranceProduct }) {
    return <NavLink to={`/products/${product.id}`}
                    className="flex flex-row items-center justify-between gap-2 p-4 border border-neutral-300 rounded hover:bg-neutral-100 transition-colors">
        <div>
            <span className="block font-semibold text-lg">{product.name}</span>
            <span>{product.type} &middot; {product.covers.length} covers</span>
        </div>
        <div className="text-right">
            {product.active ? <Pill color="success">Active</Pill> : <Pill color="warning">Inactive</Pill>}
            <span className="block font-medium mt-1">{product.basePremium}€</span>
        </div>
    </NavLink>
}
