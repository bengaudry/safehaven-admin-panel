import type {Cover} from "~/types/Cover";

export type InsuranceProductType = 'LIFE' | 'HOME' | 'TRAVEL' | 'AUTO';

export type InsuranceProduct = {
    id:  number;
    name: string;
    type: InsuranceProductType,
    description: string | null;
    basePremium: number;
    active: boolean;
    creationDatetime: Date;
    covers: Array<Cover>;
}
