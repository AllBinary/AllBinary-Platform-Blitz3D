; jpackage org.allbinary.business.user.commerce.inventory.item
; jclass ItemFactoryUnused extends Object
Global ItemFactoryUnused__sinit% = 0
Function ItemFactoryUnused__clinit%()
    If (ItemFactoryUnused__sinit <> 0) Then
        Return 0
    EndIf
    ItemFactoryUnused__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ItemFactoryUnused__initFields%(this%)
    Return 0
    Return 0
End Function
Function ItemFactoryUnused__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ItemFactoryUnused__initFields(this)
    Return 0
    Return 0
End Function
Function ItemFactoryUnused__new_0%()
    Local this%
    ItemFactoryUnused__clinit()
    this = jnew(jcid_ItemFactoryUnused, jsize_ItemFactoryUnused)
    ItemFactoryUnused__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ItemFactoryUnused__s_getInstance_1__pO%(p_hashMap%)
    Local l_hashMap%
    ItemFactoryUnused__clinit()
    l_hashMap = p_hashMap
    Return Item__new_1(l_hashMap)
    Return 0
    Return 0
End Function
Function ItemFactoryUnused__s_getInstance_1__pO%(p_request%)
    Local l_request%
    ItemFactoryUnused__clinit()
    l_request = p_request
    Return Item__new_1(jm_toHashMap_0(RequestParams__new_1(l_request)))
    Return 0
    Return 0
End Function

