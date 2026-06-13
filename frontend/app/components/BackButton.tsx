import { ChevronLeft } from "lucide-react";
import { Button } from "~/components/ui/button";
import { NavLink, type To } from "react-router";

export function BackButton({ to, label = "Back" }: { to: To; label?: string }) {
  return (
    <Button asChild className="mb-6 -mx-3" variant="ghost">
      <NavLink to={to}>
        <ChevronLeft />
        {label}
      </NavLink>
    </Button>
  );
}
