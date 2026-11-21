let arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4]
let best = arr[0]
let ans = arr[0]
for(let i=1; i<arr.length; i++){
    best = best+arr[i]>arr[i] ? best+arr[i]: arr[i]
    ans = best>ans ? best: ans
}
console.log(ans);
