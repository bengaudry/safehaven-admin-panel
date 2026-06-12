import {api} from "~/lib/api";
import type {Cover, CoverBase, CoverWithInsuranceProduct} from "~/types/Cover";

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

    /**
     * Create a new cover for a specific product
     */
    static async createCover(productId: number, cover: CoverBase): Promise<Cover> {
        try {
            const {data} = await api.post(`/products/${productId}/covers`, cover);
            return data;
        } catch (error) {
            console.error(`Error creating cover for product with id ${productId} : ${error}`);
            throw error;
        }
    }

    /**
     * Edit a covers details from its id
     */
    static async editCover(coverId: number, cover: Partial<CoverBase>): Promise<Cover> {
        try {
            const {data} = await api.patch(`/covers/${coverId}`, cover);
            return data;
        } catch (error) {
            console.error(`Error editing cover ${coverId} : ${error}`);
            throw error;
        }
    }

    /**
     * Delete a cover from its id
     */
    static async deleteCover(coverId: number): Promise<void> {
        try {
            const {data} = await api.delete(`/covers/${coverId}`);
            return data;
        } catch (error) {
            console.error(`Error deleting cover ${coverId} : ${error}`);
            throw error;
        }
    }

}
