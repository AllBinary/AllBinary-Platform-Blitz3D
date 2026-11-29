; jpackage org.allbinary.globals
; jclass UrlGlobalsViewFactory extends Object
Global UrlGlobalsViewFactory__sinit% = 0
Function UrlGlobalsViewFactory__clinit%()
    If (UrlGlobalsViewFactory__sinit <> 0) Then
        Return 0
    EndIf
    UrlGlobalsViewFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function UrlGlobalsViewFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function UrlGlobalsViewFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    UrlGlobalsViewFactory__initFields(this)
    Return 0
    Return 0
End Function
Function UrlGlobalsViewFactory__new_0%()
    Local this%
    UrlGlobalsViewFactory__clinit()
    this = jnew(jcid_UrlGlobalsViewFactory, jsize_UrlGlobalsViewFactory)
    UrlGlobalsViewFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UrlGlobalsViewFactory__s_getInstance_0%()
    Local l_logUtil%, jt_0%, l_e%, l_commonStrings%
    UrlGlobalsViewFactory__clinit()
    l_logUtil = LogUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        Return UrlGlobalsView__new_0()
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_commonStrings = CommonStrings__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_FACTORYERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(l_commonStrings), jr_str(jls_962e784ca18423d5), jgetf_GET_INSTANCE(l_commonStrings), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_962e784ca18423d5 "GlobalsViewFactory"

