/** @type {import('tailwindcss').Config} */
module.exports = {
  content: ["./src/**/*.{html,ts}", './node_modules/flowbite/**/*.js'],
  theme: {
    extend: {
      colors:{
        'main':"#f97316",
        'gray': '#919eab'}
    },
    container:{
      center:true
    }
  },
  plugins: [require('flowbite/plugin')]
,
}

