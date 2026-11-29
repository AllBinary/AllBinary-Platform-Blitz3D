; jpackage org.allbinary.business.page
; jclass PageData extends Object
; jfield PageData NAME
Global PageData__sinit% = 0
Global PageData__sv_instance% = 0
Function PageData__sget_instance%()
    PageData__clinit()
    Return PageData__sv_instance
    Return 0
End Function
Function PageData__sset_instance%(v%)
    PageData__clinit()
    PageData__sv_instance = v
    Return v
    Return 0
End Function
Function PageData__clinit%()
    If (PageData__sinit <> 0) Then
        Return 0
    EndIf
    PageData__sinit = 1
    Object__clinit()
    PageData__sv_instance = PageData__new_0()
    Return 0
    Return 0
End Function
Function PageData__initFields%(this%)
    PageData__uset_NAME(this, jr_str(jls_9520848e1ea1a4dc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PageData__s_getInstance_0%()
    PageData__clinit()
    Return PageData__sget_instance()
    Return 0
    Return 0
End Function
Function PageData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PageData__initFields(this)
    Return 0
    Return 0
End Function
Function PageData__new_0%()
    Local this%
    PageData__clinit()
    this = jnew(jcid_PageData, jsize_PageData)
    PageData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_9520848e1ea1a4dc "PAGE_NAME"

