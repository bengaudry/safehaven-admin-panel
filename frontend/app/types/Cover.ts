import type {InsuranceProduct} from "~/types/InsuranceProduct";

export type CoverBase = {
    name: string;
    coverType: string;
    coverageLimit: number;
    description: string | null;
}

export type Cover = CoverBase & {
    id: number;
}

export type CoverWithInsuranceProduct = Cover & {
    product: InsuranceProduct;
}
