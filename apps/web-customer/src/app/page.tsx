import Link from 'next/link';
import { ProductGrid } from '@/components/product/ProductGrid';
import { HeroSection } from '@/components/home/HeroSection';
import { CategorySection } from '@/components/home/CategorySection';

export default function HomePage() {
    return (
        <div className="space-y-12">
            <HeroSection />

            <section className="container mx-auto px-4">
                <h2 className="text-2xl font-bold mb-6">Shop by Category</h2>
                <CategorySection />
            </section>

            <section className="container mx-auto px-4">
                <div className="flex justify-between items-center mb-6">
                    <h2 className="text-2xl font-bold">Featured Products</h2>
                    <Link href="/products" className="text-blue-600 hover:underline">
                        View All →
                    </Link>
                </div>
                <ProductGrid featured limit={8} />
            </section>

            <section className="container mx-auto px-4">
                <h2 className="text-2xl font-bold mb-6">New Arrivals</h2>
                <ProductGrid sortBy="newest" limit={4} />
            </section>
        </div>
    );
}
