; jpackage org.allbinary.business.user.modules.admin.store.web.wizard
; jclass WizardWebStoreAdminUserFactory extends Object implements UserFactoryInterface
Global WizardWebStoreAdminUserFactory__sinit% = 0
Function WizardWebStoreAdminUserFactory__clinit%()
    If (WizardWebStoreAdminUserFactory__sinit <> 0) Then
        Return 0
    EndIf
    WizardWebStoreAdminUserFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function WizardWebStoreAdminUserFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function WizardWebStoreAdminUserFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    WizardWebStoreAdminUserFactory__initFields(this)
    Return 0
    Return 0
End Function
Function WizardWebStoreAdminUserFactory__new_0%()
    Local this%
    WizardWebStoreAdminUserFactory__clinit()
    this = jnew(jcid_WizardWebStoreAdminUserFactory, jsize_WizardWebStoreAdminUserFactory)
    WizardWebStoreAdminUserFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function WizardWebStoreAdminUserFactory__m_getInstance_0%(this%)
    Return WizardWebStoreAdminUser__new_0()
    Return 0
    Return 0
End Function
Function WizardWebStoreAdminUserFactory__m_getInstance_1__pO%(this%, p_hashMap%)
    Local l_hashMap%
    l_hashMap = p_hashMap
    Return WizardWebStoreAdminUser__new_1(l_hashMap)
    Return 0
    Return 0
End Function

