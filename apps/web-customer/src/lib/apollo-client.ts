import { ApolloClient, InMemoryCache, createHttpLink } from '@apollo/client';

const httpLink = createHttpLink({
    uri: '/api/graphql',
    credentials: 'same-origin',
});

export const apolloClient = new ApolloClient({
    link: httpLink,
    cache: new InMemoryCache({
        typePolicies: {
            Query: {
                fields: {
                    products: {
                        keyArgs: ['categoryId', 'searchQuery'],
                        merge(existing = { items: [] }, incoming) {
                            return {
                                ...incoming,
                                items: [...existing.items, ...incoming.items],
                            };
                        },
                    },
                },
            },
            Product: {
                keyFields: ['id'],
            },
            Cart: {
                keyFields: ['id'],
            },
        },
    }),
    defaultOptions: {
        watchQuery: {
            fetchPolicy: 'cache-and-network',
        },
    },
});
