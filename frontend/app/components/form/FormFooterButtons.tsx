import { Button } from "~/components/ui/button";
import { type To, useNavigate } from "react-router";
import type { PropsWithChildren } from "react";

export function FormFooterButtons({
  cancelBtnTo,
  onSubmit,
  submitBtnLabel,
  isSubmitting = false,
}: PropsWithChildren<{
  isSubmitting?: boolean;
  cancelBtnTo: To;
  submitBtnLabel: string;
  onSubmit: () => void;
}>) {
  const navigate = useNavigate();

  return (
    <div className="flex justify-end gap-3 pt-1">
      <Button
        variant="outline"
        onClick={() => navigate(cancelBtnTo)}
        disabled={isSubmitting}
      >
        Cancel
      </Button>
      <Button onClick={onSubmit} disabled={isSubmitting}>
        {submitBtnLabel}
      </Button>
    </div>
  );
}
