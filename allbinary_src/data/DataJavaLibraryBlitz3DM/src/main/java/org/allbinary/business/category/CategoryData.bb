; jpackage org.allbinary.business.category
; jclass CategoryData extends Object
; jfield CategoryData PARENT NAME PATH LABEL VIEW LEVEL REQUEST ROOTCATEGORY UNCRYPTED_EXTENSION ENCRYPTED_EXTENSION
Global CategoryData__sinit% = 0
Global CategoryData__sv_instance% = 0
Function CategoryData__sget_instance%()
    CategoryData__clinit()
    Return CategoryData__sv_instance
    Return 0
End Function
Function CategoryData__sset_instance%(v%)
    CategoryData__clinit()
    CategoryData__sv_instance = v
    Return v
    Return 0
End Function
Function CategoryData__clinit%()
    If (CategoryData__sinit <> 0) Then
        Return 0
    EndIf
    CategoryData__sinit = 1
    Object__clinit()
    CategoryData__sv_instance = CategoryData__new_0()
    Return 0
    Return 0
End Function
Function CategoryData__initFields%(this%)
    CategoryData__uset_PARENT(this, jr_str(jls_f2957adee85572d4))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryData__uset_NAME(this, jr_str(jls_9502f173eb93d1e1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryData__uset_PATH(this, jr_str(jls_914bdc06891a25d7))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryData__uset_LABEL(this, jr_str(jls_e52282b281c80847))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryData__uset_VIEW(this, jr_str(jls_2a6a594a83626f99))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryData__uset_LEVEL(this, jr_str(jls_aa55dc9f2195d2e6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryData__uset_REQUEST(this, jr_str(jls_10573b873d2fa5a3))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryData__uset_ROOTCATEGORY(this, jr_str(jls_3adbdb3ac060038a))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryData__uset_UNCRYPTED_EXTENSION(this, jgetf_UNCRYPTED_EXTENSION(CommonDataFileStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryData__uset_ENCRYPTED_EXTENSION(this, jgetf_ENCRYPTED_EXTENSION(CommonDataFileStrings__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function CategoryData__s_getInstance_0%()
    CategoryData__clinit()
    Return CategoryData__sget_instance()
    Return 0
    Return 0
End Function
Function CategoryData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CategoryData__initFields(this)
    Return 0
    Return 0
End Function
Function CategoryData__new_0%()
    Local this%
    CategoryData__clinit()
    this = jnew(jcid_CategoryData, jsize_CategoryData)
    CategoryData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_10573b873d2fa5a3 "request"
; jstr jls_2a6a594a83626f99 "CATEGORY_VIEW_CATEGORY"
; jstr jls_3adbdb3ac060038a "Category"
; jstr jls_914bdc06891a25d7 "CATEGORY_PATH"
; jstr jls_9502f173eb93d1e1 "CATEGORY_NAME"
; jstr jls_aa55dc9f2195d2e6 "CATEGORY_LEVEL"
; jstr jls_e52282b281c80847 "CATEGORY_LABEL"
; jstr jls_f2957adee85572d4 "CATEGORY_PARENT"

