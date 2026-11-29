; jpackage org.allbinary.logic.communication.http.request
; jclass NameSpaceRequestParamData extends Object
Global NameSpaceRequestParamData__sinit% = 0
Global NameSpaceRequestParamData__sv_NAME% = 0
Function NameSpaceRequestParamData__sget_NAME%()
    NameSpaceRequestParamData__clinit()
    Return NameSpaceRequestParamData__sv_NAME
    Return 0
End Function
Function NameSpaceRequestParamData__sset_NAME%(v%)
    NameSpaceRequestParamData__clinit()
    NameSpaceRequestParamData__sv_NAME = v
    Return v
    Return 0
End Function
Global NameSpaceRequestParamData__sv_VALUE% = 0
Function NameSpaceRequestParamData__sget_VALUE%()
    NameSpaceRequestParamData__clinit()
    Return NameSpaceRequestParamData__sv_VALUE
    Return 0
End Function
Function NameSpaceRequestParamData__sset_VALUE%(v%)
    NameSpaceRequestParamData__clinit()
    NameSpaceRequestParamData__sv_VALUE = v
    Return v
    Return 0
End Function
Global NameSpaceRequestParamData__sv_PROPERTIES% = 0
Function NameSpaceRequestParamData__sget_PROPERTIES%()
    NameSpaceRequestParamData__clinit()
    Return NameSpaceRequestParamData__sv_PROPERTIES
    Return 0
End Function
Function NameSpaceRequestParamData__sset_PROPERTIES%(v%)
    NameSpaceRequestParamData__clinit()
    NameSpaceRequestParamData__sv_PROPERTIES = v
    Return v
    Return 0
End Function
Global NameSpaceRequestParamData__sv_SEP% = 0
Function NameSpaceRequestParamData__sget_SEP%()
    NameSpaceRequestParamData__clinit()
    Return NameSpaceRequestParamData__sv_SEP
    Return 0
End Function
Function NameSpaceRequestParamData__sset_SEP%(v%)
    NameSpaceRequestParamData__clinit()
    NameSpaceRequestParamData__sv_SEP = v
    Return v
    Return 0
End Function
Global NameSpaceRequestParamData__sv_PROPERTIESSEPARATOR% = 0
Function NameSpaceRequestParamData__sget_PROPERTIESSEPARATOR%()
    NameSpaceRequestParamData__clinit()
    Return NameSpaceRequestParamData__sv_PROPERTIESSEPARATOR
    Return 0
End Function
Function NameSpaceRequestParamData__sset_PROPERTIESSEPARATOR%(v%)
    NameSpaceRequestParamData__clinit()
    NameSpaceRequestParamData__sv_PROPERTIESSEPARATOR = v
    Return v
    Return 0
End Function
Global NameSpaceRequestParamData__sv_DOCUMENT% = 0
Function NameSpaceRequestParamData__sget_DOCUMENT%()
    NameSpaceRequestParamData__clinit()
    Return NameSpaceRequestParamData__sv_DOCUMENT
    Return 0
End Function
Function NameSpaceRequestParamData__sset_DOCUMENT%(v%)
    NameSpaceRequestParamData__clinit()
    NameSpaceRequestParamData__sv_DOCUMENT = v
    Return v
    Return 0
End Function
Function NameSpaceRequestParamData__clinit%()
    If (NameSpaceRequestParamData__sinit <> 0) Then
        Return 0
    EndIf
    NameSpaceRequestParamData__sinit = 1
    Object__clinit()
    NameSpaceRequestParamData__sv_NAME = jr_str(jls_ad364eab56d400c2)
    NameSpaceRequestParamData__sv_VALUE = jr_str(jls_aa4242e6f45df563)
    NameSpaceRequestParamData__sv_PROPERTIES = jr_str(jls_dcb5e30251e2d181)
    NameSpaceRequestParamData__sv_SEP = jr_str(jls_c20da2fc3583fae0)
    NameSpaceRequestParamData__sv_PROPERTIESSEPARATOR = jr_str(jls_d3e350b253884599)
    NameSpaceRequestParamData__sv_DOCUMENT = jr_str(jls_e42d588854a5fcbd)
    Return 0
    Return 0
End Function
Function NameSpaceRequestParamData__initFields%(this%)
    Return 0
    Return 0
End Function
Function NameSpaceRequestParamData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    NameSpaceRequestParamData__initFields(this)
    Return 0
    Return 0
End Function
Function NameSpaceRequestParamData__new_0%()
    Local this%
    NameSpaceRequestParamData__clinit()
    this = jnew(jcid_NameSpaceRequestParamData, jsize_NameSpaceRequestParamData)
    NameSpaceRequestParamData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_aa4242e6f45df563 "INPUT_VALUE"
; jstr jls_ad364eab56d400c2 "NAMESPACE_REQUESTDATA_NAME"
; jstr jls_c20da2fc3583fae0 "_DOT_"
; jstr jls_d3e350b253884599 "_PROPDOT_"
; jstr jls_dcb5e30251e2d181 "_PROPERTIES_"
; jstr jls_e42d588854a5fcbd "NAMESPACE_REQUESTDATA_DOCUMENT"

