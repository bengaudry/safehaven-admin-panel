import type {Cover} from "~/types/Cover";

export type InsuranceProductType = 'LIFE' | 'HOME' | 'TRAVEL' | 'AUTO';

export type InsuranceProductBase = {
    name: string;
    type: InsuranceProductType,
    description: string | null;
    basePremium: number;
    active: boolean;
}

export type InsuranceProduct = InsuranceProductBase & {
    id:  number;
    creationDatetime: Date;
    covers: Array<Cover>;
}
