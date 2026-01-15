'use client';

import { useQuery } from '@apollo/client';
import { GET_PRODUCTS } from '@/lib/graphql/queries';
import { ProductCard } from './ProductCard';

interface ProductGridProps {
    categoryId?: string;
    featured?: boolean;
    sortBy?: 'newest' | 'price-asc' | 'price-desc' | 'popular';
    limit?: number;
}

export function ProductGrid({ categoryId, featured, sortBy, limit = 12 }: ProductGridProps) {
    const { data, loading, error } = useQuery(GET_PRODUCTS, {
        variables: {
            categoryId,
            page: 1,
            pageSize: limit,
            sortBy: sortBy || (featured ? 'featured' : undefined),
        },
    });

    if (loading) {
        return (
            <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
                {Array.from({ length: limit }).map((_, i) => (
                    <div key={i} className="animate-pulse">
                        <div className="bg-gray-200 aspect-square rounded-lg mb-4" />
                        <div className="bg-gray-200 h-4 rounded w-3/4 mb-2" />
                        <div className="bg-gray-200 h-4 rounded w-1/2" />
                    </div>
                ))}
            </div>
        );
    }

    if (error) {
        return (
            <div className="text-center py-8 text-red-500">
                Failed to load products. Please try again.
            </div>
        );
    }

    const products = data?.products?.items || [];

    if (products.length === 0) {
        return (
            <div className="text-center py-8 text-gray-500">
                No products found.
            </div>
        );
    }

    return (
        <div className="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-3 lg:grid-cols-4 gap-6">
            {products.map((product: any) => (
                <ProductCard key={product.id} product={product} />
            ))}
        </div>
    );
}
