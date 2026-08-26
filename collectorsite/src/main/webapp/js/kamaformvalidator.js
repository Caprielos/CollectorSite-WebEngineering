function FormChecker(form){
    this.form = form;
    this.checks = Array();
    this.errors = Array();

    this.addCheck = function(check) {
        this.checks.push(check);
    }

    this.scanStdChecks = function() {
        var inputs = this.form.getElementsByTagName("input");
        var i, j;
        for (i = 0; i < inputs.length; ++i) {
            if (inputs[i].type == "text") {
                var fldchecks = Array();
                var classes = inputs[i].name.split(/\s+/);
                for (j = 0; j < classes.length; ++j) {
                    switch (classes[j]) {
                        case "number": fldchecks.push(new ObjCheckNumber()); break;
                        case "email": fldchecks.push(CheckEmail); break;
                        case "required": fldchecks.push(new ObjCheckRequired()); break;
                    }

                }
                if (fldchecks.length > 0) {
                    this.addCheck(new InputFieldChecker(inputs[i], new ObjCombinedChecker(fldchecks)));

                }
            }
        }
    }


}


// Init così associa automaticamente
function init(){
    var i; //storiamo il numero dei form qui
    var nomi = Array();
    for (i = 0; i < document.forms.length; ++i) {
        document.forms[i].checker = new FormChecker(document.forms[i]);
    }
    console.log("Numero di form trovati: " + i);
}

window.onload = init; //associamo al caricamento della pagina il checker