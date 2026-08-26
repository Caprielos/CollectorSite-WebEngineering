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
