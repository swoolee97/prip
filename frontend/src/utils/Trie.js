class TrieNode {
  constructor() {
    this.children = {}; // 자식 노드
    this.isEndOfWord = false; // 단어의 끝인지 여부
    this.indices = []; // 관련된 데이터의 인덱스 저장
  }
}

class Trie {
  constructor() {
    this.root = new TrieNode();
  }

  insert(word, index) {
    let node = this.root;
    for (const char of word.toLowerCase()) {
      if (!node.children[char]) {
        node.children[char] = new TrieNode();
      }
      node = node.children[char];
    }
    node.isEndOfWord = true;
    node.indices.push(index); // 데이터의 인덱스 저장
  }

  search(prefix) {
    let node = this.root;
    for (const char of prefix.toLowerCase()) {
      if (!node.children[char]) {
        return []; // 일치하는 데이터 없음
      }
      node = node.children[char];
    }
    return this.collectIndices(node);
  }

  collectIndices(node) {
    const results = [];
    if (node.isEndOfWord) {
      results.push(...node.indices);
    }
    for (const child in node.children) {
      results.push(...this.collectIndices(node.children[child]));
    }
    return results;
  }
}

export default Trie;
