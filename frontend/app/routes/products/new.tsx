import type {Route} from "+types/routes/products/+types/new";

export function meta({}: Route.MetaArgs) {
    return [
        { title: "Safehaven Admin - Create a new insurance product" },
    ];
}

export default function CreateProductPage() {
    return null;
}
