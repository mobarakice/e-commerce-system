import type { Metadata } from 'next';
import { Inter } from 'next/font/google';
import './globals.css';
import { Providers } from './providers';

const inter = Inter({ subsets: ['latin'] });

export const metadata: Metadata = {
    title: 'E-Commerce Store',
    description: 'Your one-stop shop for everything',
    keywords: ['e-commerce', 'shopping', 'online store'],
};

export default function RootLayout({
    children,
}: {
    children: React.ReactNode;
}) {
    return (
        <html lang="en">
            <body className={inter.className}>
                <Providers>
                    <header className="sticky top-0 z-50 bg-white shadow-sm">
                        <nav className="container mx-auto px-4 py-4">
                            {/* Header content */}
                        </nav>
                    </header>
                    <main className="min-h-screen">{children}</main>
                    <footer className="bg-gray-800 text-white py-8">
                        {/* Footer content */}
                    </footer>
                </Providers>
            </body>
        </html>
    );
}
