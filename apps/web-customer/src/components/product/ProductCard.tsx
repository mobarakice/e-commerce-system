'use client';

import Image from 'next/image';
import Link from 'next/link';
import { useMutation } from '@apollo/client';
import { ADD_TO_CART, GET_CART } from '@/lib/graphql/queries';

interface Product {
    id: string;
    name: string;
    price: { amount: string; currency: string };
    salePrice?: { amount: string; currency: string };
    images: { url: string; altText?: string }[];
}

interface ProductCardProps {
    product: Product;
}

export function ProductCard({ product }: ProductCardProps) {
    const [addToCart, { loading }] = useMutation(ADD_TO_CART, {
        refetchQueries: [{ query: GET_CART }],
    });

    const handleAddToCart = async (e: React.MouseEvent) => {
        e.preventDefault();
        await addToCart({ variables: { productId: product.id, quantity: 1 } });
    };

    const price = parseFloat(product.price.amount);
    const salePrice = product.salePrice ? parseFloat(product.salePrice.amount) : null;
    const isOnSale = salePrice !== null && salePrice < price;

    return (
        <Link href={`/products/${product.id}`} className="group">
            <div className="bg-white rounded-lg shadow-sm overflow-hidden hover:shadow-md transition-shadow">
                <div className="relative aspect-square bg-gray-100">
                    {product.images[0] && (
                        <Image
                            src={product.images[0].url}
                            alt={product.images[0].altText || product.name}
                            fill
                            className="object-cover group-hover:scale-105 transition-transform"
                        />
                    )}
                    {isOnSale && (
                        <span className="absolute top-2 left-2 bg-red-500 text-white text-xs px-2 py-1 rounded">
                            Sale
                        </span>
                    )}
                </div>

                <div className="p-4">
                    <h3 className="font-medium text-gray-900 group-hover:text-blue-600 truncate">
                        {product.name}
                    </h3>

                    <div className="mt-2 flex items-center gap-2">
                        {isOnSale ? (
                            <>
                                <span className="text-lg font-bold text-red-600">
                                    ${salePrice?.toFixed(2)}
                                </span>
                                <span className="text-sm text-gray-400 line-through">
                                    ${price.toFixed(2)}
                                </span>
                            </>
                        ) : (
                            <span className="text-lg font-bold text-gray-900">
                                ${price.toFixed(2)}
                            </span>
                        )}
                    </div>

                    <button
                        onClick={handleAddToCart}
                        disabled={loading}
                        className="mt-3 w-full bg-blue-600 text-white py-2 rounded-lg hover:bg-blue-700 disabled:opacity-50 transition-colors"
                    >
                        {loading ? 'Adding...' : 'Add to Cart'}
                    </button>
                </div>
            </div>
        </Link>
    );
}
