
async function fetch_ip(url){
  const resp = await fetch(`https://cloudflare-dns.com/dns-query?name=${url}&type=A`, {
    headers: {
      'accept' : 'application/dns-json'
    }
  });
  const respObject = await resp.json();
  return respObject.Answer[0].data;
}

// Enter url here
const url = 'google.com'

let ip = await fetch_ip(url);


console.log(`URL: ${url}`);
console.log(`IP: ${ip}`);