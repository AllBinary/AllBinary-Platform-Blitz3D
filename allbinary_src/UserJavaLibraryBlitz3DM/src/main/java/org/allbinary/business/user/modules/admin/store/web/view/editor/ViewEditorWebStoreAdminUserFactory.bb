; jpackage org.allbinary.business.user.modules.admin.store.web.view.editor
; jclass ViewEditorWebStoreAdminUserFactory extends Object implements UserFactoryInterface
Global ViewEditorWebStoreAdminUserFactory__sinit% = 0
Function ViewEditorWebStoreAdminUserFactory__clinit%()
    If (ViewEditorWebStoreAdminUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    ViewEditorWebStoreAdminUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ViewEditorWebStoreAdminUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function ViewEditorWebStoreAdminUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ViewEditorWebStoreAdminUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function ViewEditorWebStoreAdminUserFactory__new_0%()
    Local this%
    ViewEditorWebStoreAdminUserFactory__clinit()
    this = jnew(jcid_ViewEditorWebStoreAdminUserFactory, jsize_ViewEditorWebStoreAdminUserFactory)
    ViewEditorWebStoreAdminUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ViewEditorWebStoreAdminUserFactory__m_getInstance_0%(this%)
    Return ViewEditorWebStoreAdminUser__new_0()
    Return 0
    Return 0
End Function
Function ViewEditorWebStoreAdminUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return ViewEditorWebStoreAdminUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

