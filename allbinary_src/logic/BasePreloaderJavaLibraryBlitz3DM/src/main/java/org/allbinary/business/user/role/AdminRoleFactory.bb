; jpackage org.allbinary.business.user.role
; jclass AdminRoleFactory extends Object
; jfield AdminRoleFactory adminRoles storeAdminRoles storeManagementRoles productManagementRoles reviewManagementRoles customerManagementRoles workflowManagementRoles orderManagementRoles adjusterManagementRoles shippingManagementRoles webManagementRoles
Global AdminRoleFactory__sinit% = 0
Global AdminRoleFactory__sv_instance% = 0
Function AdminRoleFactory__sget_instance%()
    AdminRoleFactory__clinit()
    Return AdminRoleFactory__sv_instance
    Return 0
End Function
Function AdminRoleFactory__sset_instance%(v%)
    AdminRoleFactory__clinit()
    AdminRoleFactory__sv_instance = v
    Return v
    Return 0
End Function
Function AdminRoleFactory__clinit%()
    If (AdminRoleFactory__sinit <> 0) Then
        Return 0
    EndIf
    AdminRoleFactory__sinit = 1
    Object__clinit()
    AdminRoleFactory__sv_instance = AdminRoleFactory__new_0()
    Return 0
    Return 0
End Function
Function AdminRoleFactory__initFields%(this%)
    AdminRoleFactory__uset_adminRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminRoleFactory__uset_storeAdminRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminRoleFactory__uset_storeManagementRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminRoleFactory__uset_productManagementRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminRoleFactory__uset_reviewManagementRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminRoleFactory__uset_customerManagementRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminRoleFactory__uset_workflowManagementRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminRoleFactory__uset_orderManagementRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminRoleFactory__uset_adjusterManagementRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminRoleFactory__uset_shippingManagementRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminRoleFactory__uset_webManagementRoles(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdminRoleFactory__s_getInstance_0%()
    AdminRoleFactory__clinit()
    Return AdminRoleFactory__sget_instance()
    Return 0
    Return 0
End Function
Function AdminRoleFactory__init_0%(this%)
    Local l_basicUserRoleFactory%
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AdminRoleFactory__initFields(this)
    l_basicUserRoleFactory = BasicUserRoleFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_adminRoles(this), jgetf_ADMINISTRATOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_storeAdminRoles(this), jgetf_ADMINISTRATOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_storeAdminRoles(this), jgetf_STOREMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_storeManagementRoles(this), jgetf_ADMINISTRATOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_storeManagementRoles(this), jgetf_STOREMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_storeManagementRoles(this), jgetf_CUSTOMERMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_storeManagementRoles(this), jgetf_ADJUSTER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_storeManagementRoles(this), jgetf_PRODUCTMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_storeManagementRoles(this), jgetf_REVIEWER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_storeManagementRoles(this), jgetf_SHIPPING(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_productManagementRoles(this), jgetf_ADMINISTRATOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_productManagementRoles(this), jgetf_STOREMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_productManagementRoles(this), jgetf_PRODUCTMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_reviewManagementRoles(this), jgetf_ADMINISTRATOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_reviewManagementRoles(this), jgetf_STOREMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_reviewManagementRoles(this), jgetf_REVIEWER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_customerManagementRoles(this), jgetf_ADMINISTRATOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_customerManagementRoles(this), jgetf_STOREMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_customerManagementRoles(this), jgetf_CUSTOMERMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_workflowManagementRoles(this), jgetf_ADMINISTRATOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_workflowManagementRoles(this), jgetf_STOREMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_workflowManagementRoles(this), jgetf_WORKFLOWEDITOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_orderManagementRoles(this), jgetf_ADMINISTRATOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_orderManagementRoles(this), jgetf_STOREMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_adjusterManagementRoles(this), jgetf_ADMINISTRATOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_adjusterManagementRoles(this), jgetf_STOREMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_adjusterManagementRoles(this), jgetf_ADJUSTER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_shippingManagementRoles(this), jgetf_ADMINISTRATOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_shippingManagementRoles(this), jgetf_STOREMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_shippingManagementRoles(this), jgetf_SHIPPING(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_webManagementRoles(this), jgetf_ADMINISTRATOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_webManagementRoles(this), jgetf_STOREMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_webManagementRoles(this), jgetf_WEBMANAGER(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_webManagementRoles(this), jgetf_WORKFLOWEDITOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hU(AdminRoleFactory__uget_webManagementRoles(this), jgetf_VIEWEDITOR(l_basicUserRoleFactory))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AdminRoleFactory__new_0%()
    Local this%
    AdminRoleFactory__clinit()
    this = jnew(jcid_AdminRoleFactory, jsize_AdminRoleFactory)
    AdminRoleFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AdminRoleFactory__m_getProductManagementRoles_0%(this%)
    Return AdminRoleFactory__uget_productManagementRoles(this)
    Return 0
    Return 0
End Function
Function AdminRoleFactory__m_getAdminRoles_0%(this%)
    Return AdminRoleFactory__uget_adminRoles(this)
    Return 0
    Return 0
End Function
Function AdminRoleFactory__m_getStoreAdminRoles_0%(this%)
    Return AdminRoleFactory__uget_storeAdminRoles(this)
    Return 0
    Return 0
End Function
Function AdminRoleFactory__m_getStoreManagementRoles_0%(this%)
    Return AdminRoleFactory__uget_storeManagementRoles(this)
    Return 0
    Return 0
End Function
Function AdminRoleFactory__m_getReviewManagementRoles_0%(this%)
    Return AdminRoleFactory__uget_reviewManagementRoles(this)
    Return 0
    Return 0
End Function
Function AdminRoleFactory__m_getCustomerManagementRoles_0%(this%)
    Return AdminRoleFactory__uget_customerManagementRoles(this)
    Return 0
    Return 0
End Function
Function AdminRoleFactory__m_getWorkflowManagementRoles_0%(this%)
    Return AdminRoleFactory__uget_workflowManagementRoles(this)
    Return 0
    Return 0
End Function
Function AdminRoleFactory__m_getWebManagementRoles_0%(this%)
    Return AdminRoleFactory__uget_webManagementRoles(this)
    Return 0
    Return 0
End Function
Function AdminRoleFactory__m_getShippingManagementRoles_0%(this%)
    Return AdminRoleFactory__uget_shippingManagementRoles(this)
    Return 0
    Return 0
End Function
Function AdminRoleFactory__m_getAdjusterManagementRoles_0%(this%)
    Return AdminRoleFactory__uget_adjusterManagementRoles(this)
    Return 0
    Return 0
End Function
Function AdminRoleFactory__m_getOrderManagementRoles_0%(this%)
    Return AdminRoleFactory__uget_orderManagementRoles(this)
    Return 0
    Return 0
End Function

