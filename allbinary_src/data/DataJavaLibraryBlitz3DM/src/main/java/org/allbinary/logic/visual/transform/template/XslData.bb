; jpackage org.allbinary.logic.visual.transform.template
; jclass XslData extends Object
; jfield XslData NAME ROOT_IMPORT_URI
Global XslData__sinit% = 0
Global XslData__sv_instance% = 0
Function XslData__sget_instance%()
    XslData__clinit()
    Return XslData__sv_instance
    Return 0
End Function
Function XslData__sset_instance%(v%)
    XslData__clinit()
    XslData__sv_instance = v
    Return v
    Return 0
End Function
Function XslData__clinit%()
    If (XslData__sinit <> 0) Then
        Return 0
    EndIf
    XslData__sinit = 1
    Object__clinit()
    XslData__sv_instance = XslData__new_0()
    Return 0
    Return 0
End Function
Function XslData__initFields%(this%)
    XslData__uset_NAME(this, jr_str(jls_00026182c94c0b11))
    If (jexc <> 0) Then
        Return 0
    EndIf
    XslData__uset_ROOT_IMPORT_URI(this, jr_str(jls_3b83ef44aac39941))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function XslData__s_getInstance_0%()
    XslData__clinit()
    Return XslData__sget_instance()
    Return 0
    Return 0
End Function
Function XslData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    XslData__initFields(this)
    Return 0
    Return 0
End Function
Function XslData__new_0%()
    Local this%
    XslData__clinit()
    this = jnew(jcid_XslData, jsize_XslData)
    XslData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_00026182c94c0b11 "XSL_NAME"
; jstr jls_3b83ef44aac39941 "ROOT_IMPORT_URI"

