import { gql } from '@apollo/client';

export const GET_PRODUCTS = gql`
  query GetProducts($categoryId: ID, $page: Int, $pageSize: Int, $sortBy: String) {
    products(categoryId: $categoryId, page: $page, pageSize: $pageSize, sortBy: $sortBy) {
      items {
        id
        name
        description
        sku
        price {
          amount
          currency
        }
        salePrice {
          amount
          currency
        }
        images {
          url
          altText
        }
        status
      }
      totalCount
      page
      pageSize
    }
  }
`;

export const GET_PRODUCT = gql`
  query GetProduct($id: ID!) {
    product(id: $id) {
      id
      name
      description
      sku
      price {
        amount
        currency
      }
      salePrice {
        amount
        currency
      }
      images {
        url
        altText
      }
      category {
        id
        name
        slug
      }
      attributes
      status
    }
  }
`;

export const GET_CATEGORIES = gql`
  query GetCategories($parentId: ID) {
    categories(parentId: $parentId) {
      id
      name
      slug
      imageUrl
      children {
        id
        name
        slug
      }
    }
  }
`;

export const GET_CART = gql`
  query GetCart {
    cart {
      id
      items {
        productId
        productName
        sku
        quantity
        unitPrice
        totalPrice
        imageUrl
      }
      subtotal
      discount
      total
      itemCount
      couponCode
    }
  }
`;

export const ADD_TO_CART = gql`
  mutation AddToCart($productId: ID!, $quantity: Int!) {
    addToCart(productId: $productId, quantity: $quantity) {
      id
      itemCount
      total
    }
  }
`;

export const UPDATE_CART_ITEM = gql`
  mutation UpdateCartItem($productId: ID!, $quantity: Int!) {
    updateCartItem(productId: $productId, quantity: $quantity) {
      id
      itemCount
      total
    }
  }
`;

export const APPLY_COUPON = gql`
  mutation ApplyCoupon($code: String!) {
    applyCoupon(code: $code) {
      success
      discount
      errorMessage
    }
  }
`;
