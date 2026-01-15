'use client';

import Link from 'next/link';
import Image from 'next/image';
import { useQuery } from '@apollo/client';
import { GET_CATEGORIES } from '@/lib/graphql/queries';

export function CategorySection() {
    const { data, loading } = useQuery(GET_CATEGORIES);

    if (loading) {
        return (
            <div className="grid grid-cols-2 md:grid-cols-4 gap-4">
                {Array.from({ length: 4 }).map((_, i) => (
                    <div key={i} className="animate-pulse">
                        <div className="bg-gray-200 aspect-square rounded-lg" />
                    </div>
                ))}
            </div>
        );
    }

    const categories = data?.categories || [];

    return (
        <div className="grid grid-cols-2 md:grid-cols-4 gap-4">
            {categories.slice(0, 8).map((category: any) => (
                <Link
                    key={category.id}
                    href={`/categories/${category.slug}`}
                    className="group relative aspect-square rounded-lg overflow-hidden bg-gray-100"
                >
                    {category.imageUrl && (
                        <Image
                            src={category.imageUrl}
                            alt={category.name}
                            fill
                            className="object-cover group-hover:scale-105 transition-transform"
                        />
                    )}
                    <div className="absolute inset-0 bg-gradient-to-t from-black/60 to-transparent" />
                    <div className="absolute bottom-4 left-4 text-white">
                        <h3 className="font-semibold text-lg">{category.name}</h3>
                    </div>
                </Link>
            ))}
        </div>
    );
}
