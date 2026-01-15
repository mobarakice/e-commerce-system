/** @type {import('next').NextConfig} */
const nextConfig = {
  reactStrictMode: true,
  
  // Enable React 19 features
  experimental: {
    reactCompiler: true,
  },
  
  // API proxy to backend
  async rewrites() {
    return [
      {
        source: '/api/graphql',
        destination: process.env.GRAPHQL_URL || 'http://localhost:8080/graphql',
      },
      {
        source: '/api/:path*',
        destination: process.env.API_URL || 'http://localhost:8080/api/:path*',
      },
    ];
  },
  
  // Image optimization
  images: {
    domains: ['localhost', 'cdn.ecommerce.com'],
    formats: ['image/avif', 'image/webp'],
  },
};

export default nextConfig;
