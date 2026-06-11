import {api} from "~/lib/api";
import type {CoverWithInsuranceProduct} from "~/types/Cover";

export class CoverService {

    /**
     * Retrieves the details of a cover with its id
     */
    static async getCoverById(id: number): Promise<CoverWithInsuranceProduct> {
        try {
            const {data} = await api.get(`/covers/${id}`);
            return data;
        } catch (error) {
            console.error(`Error fetching cover with id ${id} : ${error}`);
            throw error;
        }
    }

}
