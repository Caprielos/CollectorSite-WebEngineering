function kamaSearch(input){

    c = getServletContext();
    if (c === "") c = "home";

    if(input == ''){
        $("#contenuto").hide().load(c+" #contenuto").fadeIn('1000');
        return;
    }

    console.log("Servlet context: "+ c);

    /*stringbuilder perchè jquery è stronzo e se faccio  $("#contenuto").hide().load("search?key="+ input +" #contenuto").fadeIn('1000');
        non funziona. io boh
        -kama */


    input = input.replace(/\s/g, "-")
    s = "search?key=" + input + " > #contenuto";
    $("#contenuto").hide().load(s, function() {

        $('.fakebtn').on('click', function(){
            switch ($('.fakebtn:checked').val()){
                case 'a':
                    $('#labelGenerale').addClass("is-active");
                    $('#labelUtenti').removeClass("is-active");
                    $('#labelCollezioni').removeClass("is-active");
                    break;
                case 'b':
                    $('#labelGenerale').removeClass("is-active");
                    $('#labelUtenti').addClass("is-active");
                    $('#labelCollezioni').removeClass("is-active");
                    break;
                case 'c':
                    $('#labelGenerale').removeClass("is-active");
                    $('#labelUtenti').removeClass("is-active");
                    $('#labelCollezioni').addClass("is-active");
            }
        });

    }).fadeIn('1000');


}

function getServletContext() {
    var scc = window.location.href.toString().split('/');
    return scc[4];
}
