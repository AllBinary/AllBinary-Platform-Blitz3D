; jpackage org.allbinary.business.user.role
; jclass UserRoleFactory extends Object
; jfield UserRoleFactory basicUserRoleFactory INSTALLER ADMINISTRATOR CUSTOMER SUBSCRIBERCUSTOMER WHOLESALECUSTOMER STOREMANAGER PRODUCTMANAGER CUSTOMERMANAGER PAYMENTMANAGER ORDERMANAGER WEBMANAGER REVIEWER SHIPPING ADJUSTER WORKFLOWEDITOR WIZARD VIEWEDITOR
Global UserRoleFactory__sinit% = 0
Global UserRoleFactory__sv_instance% = 0
Function UserRoleFactory__sget_instance%()
    UserRoleFactory__clinit()
    Return UserRoleFactory__sv_instance
    Return 0
End Function
Function UserRoleFactory__sset_instance%(v%)
    UserRoleFactory__clinit()
    UserRoleFactory__sv_instance = v
    Return v
    Return 0
End Function
Function UserRoleFactory__clinit%()
    If (UserRoleFactory__sinit <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__sinit = 1
    Object__clinit()
    UserRoleFactory__sv_instance = UserRoleFactory__new_0()
    Return 0
    Return 0
End Function
Function UserRoleFactory__initFields%(this%)
    UserRoleFactory__uset_basicUserRoleFactory(this, BasicUserRoleFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_INSTALLER(this, UserRoleB__new_2(jgetf_INSTALLER(UserRoleFactory__uget_basicUserRoleFactory(this)), 0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_ADMINISTRATOR(this, UserRoleB__new_2(jgetf_ADMINISTRATOR(UserRoleFactory__uget_basicUserRoleFactory(this)), AdminUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_CUSTOMER(this, UserRoleB__new_2(jgetf_CUSTOMER(UserRoleFactory__uget_basicUserRoleFactory(this)), UserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_SUBSCRIBERCUSTOMER(this, UserRoleB__new_2(jgetf_SUBSCRIBERCUSTOMER(UserRoleFactory__uget_basicUserRoleFactory(this)), SubscriberUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_WHOLESALECUSTOMER(this, UserRoleB__new_2(jgetf_WHOLESALECUSTOMER(UserRoleFactory__uget_basicUserRoleFactory(this)), WholesaleUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_STOREMANAGER(this, UserRoleB__new_2(jgetf_STOREMANAGER(UserRoleFactory__uget_basicUserRoleFactory(this)), StoreAdminUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_PRODUCTMANAGER(this, UserRoleB__new_2(jgetf_PRODUCTMANAGER(UserRoleFactory__uget_basicUserRoleFactory(this)), ProductStoreAdminUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_CUSTOMERMANAGER(this, UserRoleB__new_2(jgetf_CUSTOMERMANAGER(UserRoleFactory__uget_basicUserRoleFactory(this)), CustomerStoreAdminUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_PAYMENTMANAGER(this, UserRoleB__new_2(jgetf_PAYMENTMANAGER(UserRoleFactory__uget_basicUserRoleFactory(this)), PaymentStoreAdminUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_ORDERMANAGER(this, UserRoleB__new_2(jgetf_ORDERMANAGER(UserRoleFactory__uget_basicUserRoleFactory(this)), OrderStoreAdminUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_WEBMANAGER(this, UserRoleB__new_2(jgetf_WEBMANAGER(UserRoleFactory__uget_basicUserRoleFactory(this)), WebStoreAdminUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_REVIEWER(this, UserRoleB__new_2(jgetf_REVIEWER(UserRoleFactory__uget_basicUserRoleFactory(this)), ReviewOrderStoreAdminUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_SHIPPING(this, UserRoleB__new_2(jgetf_SHIPPING(UserRoleFactory__uget_basicUserRoleFactory(this)), ShipOrderStoreAdminUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_ADJUSTER(this, UserRoleB__new_2(jgetf_ADJUSTER(UserRoleFactory__uget_basicUserRoleFactory(this)), AdjustOrderStoreAdminUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_WORKFLOWEDITOR(this, UserRoleB__new_2(jgetf_WORKFLOWEDITOR(UserRoleFactory__uget_basicUserRoleFactory(this)), WorkflowEditorWebStoreAdminUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_WIZARD(this, UserRoleB__new_2(jgetf_WIZARD(UserRoleFactory__uget_basicUserRoleFactory(this)), WizardWebStoreAdminUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    UserRoleFactory__uset_VIEWEDITOR(this, UserRoleB__new_2(jgetf_VIEWEDITOR(UserRoleFactory__uget_basicUserRoleFactory(this)), ViewEditorWebStoreAdminUserFactory__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function UserRoleFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return UserRoleFactory__initFields(this)
    Return 0
End Function
Function UserRoleFactory__new_0%()
    Local this%
    UserRoleFactory__clinit()
    this = jnew(jcid_UserRoleFactory, jsize_UserRoleFactory)
    UserRoleFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function UserRoleFactory__s_getInstance_0%()
    UserRoleFactory__clinit()
    Return UserRoleFactory__sget_instance()
    Return 0
    Return 0
End Function

