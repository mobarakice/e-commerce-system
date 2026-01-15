import Link from 'next/link';

export function HeroSection() {
    return (
        <section className="relative bg-gradient-to-r from-blue-600 to-purple-600 text-white">
            <div className="container mx-auto px-4 py-20 md:py-32">
                <div className="max-w-2xl">
                    <h1 className="text-4xl md:text-5xl font-bold mb-6">
                        Discover Amazing Products
                    </h1>
                    <p className="text-xl text-blue-100 mb-8">
                        Shop the latest trends with exclusive deals and free shipping on orders over $50.
                    </p>
                    <div className="flex flex-col sm:flex-row gap-4">
                        <Link
                            href="/products"
                            className="inline-block bg-white text-blue-600 px-8 py-3 rounded-lg font-semibold hover:bg-gray-100 transition-colors text-center"
                        >
                            Shop Now
                        </Link>
                        <Link
                            href="/categories"
                            className="inline-block border-2 border-white text-white px-8 py-3 rounded-lg font-semibold hover:bg-white/10 transition-colors text-center"
                        >
                            Browse Categories
                        </Link>
                    </div>
                </div>
            </div>

            {/* Decorative background pattern */}
            <div className="absolute inset-0 opacity-10">
                <svg className="w-full h-full" viewBox="0 0 100 100" preserveAspectRatio="none">
                    <pattern id="grid" width="10" height="10" patternUnits="userSpaceOnUse">
                        <circle cx="5" cy="5" r="1" fill="currentColor" />
                    </pattern>
                    <rect width="100" height="100" fill="url(#grid)" />
                </svg>
            </div>
        </section>
    );
}
