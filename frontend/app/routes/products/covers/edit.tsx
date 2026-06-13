import {useState} from "react";
import {useNavigate, useParams} from "react-router";
import type {Route} from "+types/routes/products/covers/+types/edit";

import {Button} from "~/components/ui/button";
import {Card, CardContent, CardHeader, CardTitle} from "~/components/ui/card";
import {Input} from "~/components/ui/input";
import {Label} from "~/components/ui/label";
import {Textarea} from "~/components/ui/textarea";
import {cn} from "~/lib/utils";

import {CoverService} from "~/services/CoverService";
import type {Cover, CoverBase} from "~/types/Cover";
import {PageWrapper} from "~/components/PageWrapper";
import {BackButton} from "~/components/BackButton";

export function meta({}: Route.MetaArgs) {
    return [{title: "Safehaven Admin - Edit cover"}];
}

export async function loader({params}: Route.LoaderArgs): Promise<{ data: Cover, error: null } | {
    data: null,
    error: string
}> {
    try {
        const cover = await CoverService.getCoverById(parseInt(params.coverId));
        return {data: cover, error: null};
    } catch {
        return {data: null, error: "Could not fetch cover details. Try to refresh the page."};
    }
}

export default function EditCoverPage({loaderData}: Route.ComponentProps) {
    const navigate = useNavigate();
    const {id, coverId} = useParams<{ id: string; coverId: string }>();
    const productId = Number(id);
    const coverIdNum = Number(coverId);

    if (loaderData.error !== null) {
        navigate(`/products/${productId}`);
        return null;
    }

    const prevCover = loaderData.data;

    const [name, setName] = useState(prevCover.name);
    const [coverType, setCoverType] = useState(prevCover.coverType);
    const [coverageLimit, setCoverageLimit] = useState(prevCover.coverageLimit);
    const [description, setDescription] = useState(prevCover.description);

    const [errors, setErrors] = useState<Partial<Record<keyof CoverBase, string>>>({});
    const [isSubmitting, setIsSubmitting] = useState(false);

    function validate(): boolean {
        const next: typeof errors = {};

        if (!name.trim()) next.name = "Cover name is required.";
        if (!coverType.trim()) next.coverType = "Cover type is required.";

        if (!coverageLimit || isNaN(coverageLimit) || coverageLimit < 0) {
            next.coverageLimit = "Enter a valid coverage limit (≥ 0).";
        }

        setErrors(next);
        return Object.keys(next).length === 0;
    }

    async function handleSubmit() {
        if (!validate()) return;

        const payload: Partial<CoverBase> = {
            name: name.trim(),
            coverType: coverType.trim(),
            coverageLimit,
            description: description?.trim() || null,
        };

        try {
            setIsSubmitting(true);
            await CoverService.editCover(coverIdNum, payload);
            navigate(`/products/${productId}`);
        } catch {
            setErrors({name: "Failed to save changes. Please try again."});
        } finally {
            setIsSubmitting(false);
        }
    }

    return (
        <PageWrapper title="Edit Cover" Before={<BackButton to={`/products/${productId}`} />}>
            <Card>
                <CardHeader>
                    <CardTitle className="text-base">Cover details</CardTitle>
                </CardHeader>
                <CardContent className="space-y-5">
                    {/* Name */}
                    <div className="space-y-1.5">
                        <Label htmlFor="name">
                            Cover name <span className="text-destructive">*</span>
                        </Label>
                        <Input
                            id="name"
                            placeholder="e.g. Fire & Water Damage"
                            value={name}
                            onChange={(e) => setName(e.target.value)}
                            className={cn(errors.name && "border-destructive focus-visible:ring-destructive")}
                        />
                        {errors.name && (
                            <p className="text-xs text-destructive">{errors.name}</p>
                        )}
                    </div>

                    {/* Cover type */}
                    <div className="space-y-1.5">
                        <Label htmlFor="coverType">
                            Cover type <span className="text-destructive">*</span>
                        </Label>
                        <Input
                            id="coverType"
                            placeholder="e.g. PROPERTY_DAMAGE"
                            value={coverType}
                            onChange={(e) => setCoverType(e.target.value)}
                            className={cn(errors.coverType && "border-destructive focus-visible:ring-destructive")}
                        />
                        {errors.coverType && (
                            <p className="text-xs text-destructive">{errors.coverType}</p>
                        )}
                    </div>

                    {/* Description */}
                    <div className="space-y-1.5">
                        <Label htmlFor="description">Description</Label>
                        <Textarea
                            id="description"
                            placeholder="Describe what this cover includes and any exclusions…"
                            value={description ?? ""}
                            onChange={(e) => setDescription(e.target.value)}
                            rows={4}
                        />
                    </div>
                </CardContent>
            </Card>

            <Card className="my-4">
                <CardHeader>
                    <CardTitle className="text-base">Coverage</CardTitle>
                </CardHeader>
                <CardContent>
                    <div className="space-y-1.5">
                        <Label htmlFor="coverageLimit">
                            Coverage limit <span className="text-destructive">*</span>
                        </Label>
                        <div className="relative">
                            <span className="absolute left-3 top-1/2 -translate-y-1/2 text-muted-foreground text-sm pointer-events-none">
                                €
                            </span>
                            <Input
                                id="coverageLimit"
                                type="number"
                                min={0}
                                step={0.01}
                                placeholder="0.00"
                                className={cn(
                                    "pl-7",
                                    errors.coverageLimit && "border-destructive focus-visible:ring-destructive"
                                )}
                                value={coverageLimit}
                                onChange={(e) => setCoverageLimit(parseFloat(e.target.value))}
                            />
                        </div>
                        {errors.coverageLimit && (
                            <p className="text-xs text-destructive">{errors.coverageLimit}</p>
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
