import type {Cover} from "~/types/Cover";

export enum InsuranceProductType {
    LIFE = 'LIFE',
    HOME = 'HOME',
    TRAVEL = 'TRAVEL',
    AUTO = 'AUTO',
}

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
