import {api} from "~/lib/api";
import type {InsuranceProduct, InsuranceProductBase} from "~/types/InsuranceProduct";
import type {Cover} from "~/types/Cover";

export class InsuranceProductService {

    /**
     * Retrieves the list of all insurance products
     */
    static async getAllInsuranceProducts(): Promise<Array<InsuranceProduct>> {
        try {
            const {data} = await api.get('/products');
            return data.map(this.parseInsuranceProductResponse);
        } catch (error) {
            console.error('Error fetching insurance products:', error);
            throw error;
        }
    }

    /**
     * Retrieves the details of an insurance product with its id
     */
    static async getInsuranceProductById(id: number): Promise<InsuranceProduct> {
        try {
            const {data} = await api.get(`/products/${id}`);
            return this.parseInsuranceProductResponse(data);
        } catch (error) {
            console.error(`Error fetching insurance product with id ${id} : ${error}`);
            throw error;
        }
    }

    /**
     * Retrieves the list of covers associated to an insurance product with its id
     */
    static async getProductCovers(productId: number): Promise<Array<Cover>> {
        try {
            const {data} = await api.get(`/products/${productId}/covers`);
            return data;
        } catch (error) {
            console.error(`Error fetching insurance product covers with product id ${productId} : ${error}`);
            throw error;
        }
    }

    /**
     * Create a new insurance product
     */
    static async createProduct(product: InsuranceProductBase): Promise<InsuranceProduct> {
        try {
            const {data} = await api.post(`/products`, product);
            return data;
        } catch (error) {
            console.error(`Error creating insurance product : ${error}`);
            throw error;
        }
    }

    /**
     * Edit an insurance product
     */
    static async editProduct(productId: number, product: Partial<InsuranceProductBase>): Promise<InsuranceProduct> {
        try {
            const {data} = await api.patch(`/products/${productId}`, product);
            return data;
        } catch (error) {
            console.error(`Error editing insurance product ${productId} : ${error}`);
            throw error;
        }
    }

    /**
     * Delete an insurance product
     */
    static async deleteProduct(productId: number): Promise<void> {
        try {
            await api.delete(`/products/${productId}`);
        } catch (error) {
            console.error(`Error deleting insurance product ${productId} : ${error}`);
            throw error;
        }
    }


    private static parseInsuranceProductResponse(response: any): InsuranceProduct {
        return {
            id: response.id,
            name: response.name,
            type: response.type,
            description: response.description,
            basePremium: response.basePremium,
            active: response.active,
            creationDatetime: new Date(response.creationDatetime),
            covers: response.covers
        };
    }

}
