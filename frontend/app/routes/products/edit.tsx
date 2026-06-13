import {useEffect, useState} from "react";
import {useNavigate, useParams} from "react-router";
import type {Route} from "+types/routes/products/+types/edit";

import {Button} from "~/components/ui/button";
import {Card, CardContent, CardHeader, CardTitle} from "~/components/ui/card";
import {Input} from "~/components/ui/input";
import {Label} from "~/components/ui/label";
import {Textarea} from "~/components/ui/textarea";
import {cn} from "~/lib/utils";

import {InsuranceProductService} from "~/services/InsuranceProductService";
import type {InsuranceProduct, InsuranceProductBase, InsuranceProductType} from "~/types/InsuranceProduct";
import {PageWrapper} from "~/components/PageWrapper";
import {BackButton} from "~/components/BackButton";

export function meta({}: Route.MetaArgs) {
    return [{title: "Safehaven Admin - Edit insurance product"}];
}

const PRODUCT_TYPES = ["LIFE", "HOME", "TRAVEL", "AUTO"];

export async function loader({params}: Route.LoaderArgs): Promise<{ data: InsuranceProduct, error: null } | {
    data: null,
    error: string
}> {
    try {
        const product = await InsuranceProductService.getInsuranceProductById(parseInt(params.id));
        return {data: product, error: null};
    } catch (error) {
        return {data: null, error: "Could not fetch insurance product details. Try to refresh the page."};
    }
}

export default function EditProductPage({loaderData}: Route.ComponentProps) {
    const navigate = useNavigate();
    const {id} = useParams<{ id: string }>();
    const productId = Number(id);

    if (loaderData.error !== null) {
        navigate(`/products/${productId}`);
        return null;
    }

    const prevProduct = loaderData.data;

    const [name, setName] = useState(prevProduct.name);
    const [type, setType] = useState<InsuranceProductType>(prevProduct.type);
    const [description, setDescription] = useState(prevProduct.description);
    const [basePremium, setBasePremium] = useState(prevProduct.basePremium);

    const [errors, setErrors] = useState<Partial<Record<keyof InsuranceProductBase | "type", string>>>({});
    const [isSubmitting, setIsSubmitting] = useState(false);

    function validate(): boolean {
        const next: typeof errors = {};

        if (!name.trim()) next.name = "Product name is required.";
        if (!type) next.type = "Please select a product type.";

        if (!basePremium || isNaN(basePremium) || basePremium < 0) {
            next.basePremium = "Enter a valid base premium (≥ 0).";
        }

        setErrors(next);
        return Object.keys(next).length === 0;
    }

    async function handleSubmit() {
        if (!validate() || !type) return;

        const payload: Partial<InsuranceProductBase> = {
            name: name.trim(),
            type,
            description: description?.trim() || null,
            basePremium,
        };

        try {
            setIsSubmitting(true);
            await InsuranceProductService.editProduct(productId, payload);
            navigate(`/products/${productId}`);
        } catch {
            setErrors({name: "Failed to save changes. Please try again."});
        } finally {
            setIsSubmitting(false);
        }
    }

    return (
        <PageWrapper title="Edit Product" Before={<BackButton to={`/products/${productId}`} />}>
            <Card>
                <CardHeader>
                    <CardTitle className="text-base">Basic information</CardTitle>
                </CardHeader>
                <CardContent className="space-y-5">
                    {/* Name */}
                    <div className="space-y-1.5">
                        <Label htmlFor="name">
                            Product name <span className="text-destructive">*</span>
                        </Label>
                        <Input
                            id="name"
                            placeholder="e.g. Premium Home Cover"
                            value={name}
                            onChange={(e) => setName(e.target.value)}
                            className={cn(errors.name && "border-destructive focus-visible:ring-destructive")}
                        />
                        {errors.name && (
                            <p className="text-xs text-destructive">{errors.name}</p>
                        )}
                    </div>

                    {/* Type */}
                    <div className="space-y-1.5">
                        <Label>
                            Product type <span className="text-destructive">*</span>
                        </Label>
                        <div className="grid grid-cols-4 gap-3">
                            {PRODUCT_TYPES.map((pt) => (
                                <button
                                    key={pt}
                                    type="button"
                                    onClick={() => setType(pt as InsuranceProductType)}
                                    className={cn(
                                        "flex flex-col items-center gap-1.5 rounded-xl border-2 px-3 py-3.5 text-sm font-medium transition-all",
                                        "hover:border-primary/50 hover:bg-primary/5",
                                        "disabled:pointer-events-none disabled:opacity-50",
                                        type === pt
                                            ? "border-primary bg-primary/10 text-primary"
                                            : "border-border text-muted-foreground"
                                    )}
                                >
                                    <span className="text-xs font-semibold tracking-wide">{pt}</span>
                                </button>
                            ))}
                        </div>
                        {errors.type && (
                            <p className="text-xs text-destructive">{errors.type}</p>
                        )}
                    </div>

                    {/* Description */}
                    <div className="space-y-1.5">
                        <Label htmlFor="description">Description</Label>
                        <Textarea
                            id="description"
                            placeholder="Describe what this product covers, who it's for, and any key features…"
                            value={description ?? ""}
                            onChange={(e) => setDescription(e.target.value)}
                            rows={4}
                        />
                    </div>
                </CardContent>
            </Card>

            <Card className="my-4">
                <CardHeader>
                    <CardTitle className="text-base">Pricing</CardTitle>
                </CardHeader>
                <CardContent>
                    <div className="space-y-1.5">
                        <Label htmlFor="basePremium">
                            Base premium <span className="text-destructive">*</span>
                        </Label>
                        <div className="relative">
                            <span
                                className="absolute left-3 top-1/2 -translate-y-1/2 text-muted-foreground text-sm pointer-events-none">
                                €
                            </span>
                            <Input
                                id="basePremium"
                                type="number"
                                min={0}
                                step={0.01}
                                placeholder="0.00"
                                className={cn(
                                    "pl-7",
                                    errors.basePremium && "border-destructive focus-visible:ring-destructive"
                                )}
                                value={basePremium}
                                onChange={(e) => setBasePremium(parseFloat(e.target.value))}
                            />
                        </div>
                        {errors.basePremium && (
                            <p className="text-xs text-destructive">{errors.basePremium}</p>
                        )}
                    </div>
                </CardContent>
            </Card>

            <div className="flex justify-end gap-3 pt-1">
                <Button
                    variant="outline"
                    onClick={() => navigate(`/products/${productId}`)}
                    disabled={isSubmitting}
                >
                    Cancel
                </Button>
                <Button onClick={handleSubmit} disabled={isSubmitting}>
                    {isSubmitting ? "Saving…" : "Save changes"}
                </Button>
            </div>
        </PageWrapper>
    );
}
