import type {InsuranceProduct} from "~/types/InsuranceProduct";

export type Cover = {
    id: number;
    name: string;
    coverType: string;
    coverageLimit: number;
    description: string | null;
}

export type CoverWithInsuranceProduct = Cover & {
    product: InsuranceProduct;
}
