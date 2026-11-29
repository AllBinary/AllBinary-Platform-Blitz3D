; jpackage org.allbinary.globals
; jclass UrlGlobalsData extends Object
Global UrlGlobalsData__sinit% = 0
Global UrlGlobalsData__sv_NAME% = 0
Function UrlGlobalsData__sget_NAME%()
    UrlGlobalsData__clinit()
    Return UrlGlobalsData__sv_NAME
    Return 0
End Function
Function UrlGlobalsData__sset_NAME%(v%)
    UrlGlobalsData__clinit()
    UrlGlobalsData__sv_NAME = v
    Return v
    Return 0
End Function
Global UrlGlobalsData__sv_WEBAPPPATH% = 0
Function UrlGlobalsData__sget_WEBAPPPATH%()
    UrlGlobalsData__clinit()
    Return UrlGlobalsData__sv_WEBAPPPATH
    Return 0
End Function
Function UrlGlobalsData__sset_WEBAPPPATH%(v%)
    UrlGlobalsData__clinit()
    UrlGlobalsData__sv_WEBAPPPATH = v
    Return v
    Return 0
End Function
Global UrlGlobalsData__sv_TESTINGMODE% = 0
Function UrlGlobalsData__sget_TESTINGMODE%()
    UrlGlobalsData__clinit()
    Return UrlGlobalsData__sv_TESTINGMODE
    Return 0
End Function
Function UrlGlobalsData__sset_TESTINGMODE%(v%)
    UrlGlobalsData__clinit()
    UrlGlobalsData__sv_TESTINGMODE = v
    Return v
    Return 0
End Function
Global UrlGlobalsData__sv_TESTINGHTMLPATH% = 0
Function UrlGlobalsData__sget_TESTINGHTMLPATH%()
    UrlGlobalsData__clinit()
    Return UrlGlobalsData__sv_TESTINGHTMLPATH
    Return 0
End Function
Function UrlGlobalsData__sset_TESTINGHTMLPATH%(v%)
    UrlGlobalsData__clinit()
    UrlGlobalsData__sv_TESTINGHTMLPATH = v
    Return v
    Return 0
End Function
Global UrlGlobalsData__sv_MAINPATH% = 0
Function UrlGlobalsData__sget_MAINPATH%()
    UrlGlobalsData__clinit()
    Return UrlGlobalsData__sv_MAINPATH
    Return 0
End Function
Function UrlGlobalsData__sset_MAINPATH%(v%)
    UrlGlobalsData__clinit()
    UrlGlobalsData__sv_MAINPATH = v
    Return v
    Return 0
End Function
Function UrlGlobalsData__clinit%()
    If (UrlGlobalsData__sinit <> 0) Then
        Return 0
    EndIf
    UrlGlobalsData__sinit = 1
    Object__clinit()
    UrlGlobalsData__sv_NAME = jr_str(jls_2dd58304010bd861)
    UrlGlobalsData__sv_WEBAPPPATH = jr_str(jls_4c1d310f3c28e1f3)
    UrlGlobalsData__sv_TESTINGMODE = jr_str(jls_2359b847531ec829)
    UrlGlobalsData__sv_TESTINGHTMLPATH = jr_str(jls_1f0a334b63cf6c30)
    UrlGlobalsData__sv_MAINPATH = jr_str(jls_c675a569ac483350)
    Return 0
    Return 0
End Function
Function UrlGlobalsData__initFields%(this%)
    Return 0
    Return 0
End Function
Function UrlGlobalsData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UrlGlobalsData__initFields(this)
    Return 0
    Return 0
End Function
Function UrlGlobalsData__new_0%()
    Local this%
    UrlGlobalsData__clinit()
    this = jnew(jcid_UrlGlobalsData, jsize_UrlGlobalsData)
    UrlGlobalsData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_1f0a334b63cf6c30 "URLGLOBALS_TESTINGHTMLPATH"
; jstr jls_2359b847531ec829 "URLGLOBALS_TESTINGMODE"
; jstr jls_2dd58304010bd861 "URLGLOBALS_NAME"
; jstr jls_4c1d310f3c28e1f3 "URLGLOBALS_WEBAPPPATH"
; jstr jls_c675a569ac483350 "URLGLOBALS_MAINPATH"

