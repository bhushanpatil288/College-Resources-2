function getDomainNameFromURL(url){
  const urlObj = new URL('https://www.youtube.com/watch?v=2JYT5f2isg4&t=1404s');
  const domain = urlObj.hostname;
  return domain;
}

const url = 'https://www.youtube.com/watch?v=2JYT5f2isg4&t=1404s';
const domainName = getDomainNameFromURL(url);
console.log(`The domain name for ${url} is "${domainName}"`);