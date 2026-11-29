; jpackage org.allbinary.logic.visual.dhtml.html.head.meta
; jclass HtmlMetaData extends Object
; jfield HtmlMetaData NAME LABEL VALUE
Global HtmlMetaData__sinit% = 0
Global HtmlMetaData__sv_instance% = 0
Function HtmlMetaData__sget_instance%()
    HtmlMetaData__clinit()
    Return HtmlMetaData__sv_instance
    Return 0
End Function
Function HtmlMetaData__sset_instance%(v%)
    HtmlMetaData__clinit()
    HtmlMetaData__sv_instance = v
    Return v
    Return 0
End Function
Function HtmlMetaData__clinit%()
    If (HtmlMetaData__sinit <> 0) Then
        Return 0
    EndIf
    HtmlMetaData__sinit = 1
    Object__clinit()
    HtmlMetaData__sv_instance = HtmlMetaData__new_0()
    Return 0
    Return 0
End Function
Function HtmlMetaData__initFields%(this%)
    HtmlMetaData__uset_NAME(this, jr_str(jls_ca591b22b002c2c5))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlMetaData__uset_LABEL(this, jr_str(jls_3d61e078e4babf57))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlMetaData__uset_VALUE(this, jr_str(jls_e9a23cbc45515895))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HtmlMetaData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    HtmlMetaData__initFields(this)
    Return 0
    Return 0
End Function
Function HtmlMetaData__new_0%()
    Local this%
    HtmlMetaData__clinit()
    this = jnew(jcid_HtmlMetaData, jsize_HtmlMetaData)
    HtmlMetaData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HtmlMetaData__s_getInstance_0%()
    HtmlMetaData__clinit()
    Return HtmlMetaData__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_3d61e078e4babf57 "HTMLMETA_LABEL"
; jstr jls_ca591b22b002c2c5 "HTMLMETA_NAME"
; jstr jls_e9a23cbc45515895 "meta"

