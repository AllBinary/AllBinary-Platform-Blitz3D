; jpackage org.allbinary.business.user.role
; jclass BasicUserRoleFactory extends Object
; jfield BasicUserRoleFactory INACTIVITYTIMEOUT CUSTOMERTIMEOUT CUSTOMERMAXSESSIONTIME MAXSESSIONTIME INSTALLER ADMINISTRATOR CUSTOMER SUBSCRIBERCUSTOMER WHOLESALECUSTOMER STOREMANAGER PRODUCTMANAGER CUSTOMERMANAGER PAYMENTMANAGER ORDERMANAGER WEBMANAGER REVIEWER SHIPPING ADJUSTER WORKFLOWEDITOR WIZARD VIEWEDITOR
Global BasicUserRoleFactory__sinit% = 0
Global BasicUserRoleFactory__sv_instance% = 0
Function BasicUserRoleFactory__sget_instance%()
    BasicUserRoleFactory__clinit()
    Return BasicUserRoleFactory__sv_instance
    Return 0
End Function
Function BasicUserRoleFactory__sset_instance%(v%)
    BasicUserRoleFactory__clinit()
    BasicUserRoleFactory__sv_instance = v
    Return v
    Return 0
End Function
Function BasicUserRoleFactory__clinit%()
    If (BasicUserRoleFactory__sinit <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__sinit = 1
    Object__clinit()
    BasicUserRoleFactory__sv_instance = BasicUserRoleFactory__new_0()
    Return 0
    Return 0
End Function
Function BasicUserRoleFactory__initFields%(this%)
    BasicUserRoleFactory__uset_INACTIVITYTIMEOUT(this, 360000000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_CUSTOMERTIMEOUT(this, 360000000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_CUSTOMERMAXSESSIONTIME(this, 360000000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_MAXSESSIONTIME(this, 360000000)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_INSTALLER(this, BasicUserRole__new_4(jr_str(jls_d1be377656960ed0), 16, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_ADMINISTRATOR(this, BasicUserRole__new_4(jr_str(jls_7b7bc2512ee1fedc), 0, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_CUSTOMER(this, BasicUserRole__new_5(jr_str(jls_44a0bfafc21a1c7e), jr_str(jls_f64b282f1c08246d), 1, BasicUserRoleFactory__uget_CUSTOMERTIMEOUT(this), BasicUserRoleFactory__uget_CUSTOMERMAXSESSIONTIME(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_SUBSCRIBERCUSTOMER(this, BasicUserRole__new_5(jr_str(jls_88140b6243c4e01f), jr_str(jls_9e66b5110db52042), 2, BasicUserRoleFactory__uget_CUSTOMERTIMEOUT(this), BasicUserRoleFactory__uget_CUSTOMERMAXSESSIONTIME(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_WHOLESALECUSTOMER(this, BasicUserRole__new_5(jr_str(jls_48eb3072514369ed), jr_str(jls_f22d9ba39ab58d4c), 3, BasicUserRoleFactory__uget_CUSTOMERTIMEOUT(this), BasicUserRoleFactory__uget_CUSTOMERMAXSESSIONTIME(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_STOREMANAGER(this, BasicUserRole__new_5(jr_str(jls_ca3171037ebd669b), jr_str(jls_c6a6bfcb63c956c7), 4, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_PRODUCTMANAGER(this, BasicUserRole__new_5(jr_str(jls_f5c9505173e6afdb), jr_str(jls_a147da59e119a6d4), 5, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_CUSTOMERMANAGER(this, BasicUserRole__new_5(jr_str(jls_5bc60ecde7504983), jr_str(jls_687c52e502e11bed), 6, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_PAYMENTMANAGER(this, BasicUserRole__new_5(jr_str(jls_2a8bc497dcbd835f), jr_str(jls_6b6fbebd8432c701), 7, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_ORDERMANAGER(this, BasicUserRole__new_5(jr_str(jls_031ea2bfa399dba5), jr_str(jls_48c2f5d250dc2904), 8, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_WEBMANAGER(this, BasicUserRole__new_5(jr_str(jls_010ced30093e9a2a), jr_str(jls_2bf793b79de5b5ef), 9, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_REVIEWER(this, BasicUserRole__new_4(jr_str(jls_8e58cd87f299532b), 10, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_SHIPPING(this, BasicUserRole__new_4(jr_str(jls_ea9cf7e47ff33b2b), 11, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_ADJUSTER(this, BasicUserRole__new_4(jr_str(jls_ad5e65af334ab464), 12, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_WORKFLOWEDITOR(this, BasicUserRole__new_5(jr_str(jls_f79f77ea530f1435), jr_str(jls_bcf5a2b9757c85d0), 13, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_WIZARD(this, BasicUserRole__new_5(jr_str(jls_4174d69ec21cd193), jr_str(jls_85cdc138fa316e49), 14, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicUserRoleFactory__uset_VIEWEDITOR(this, BasicUserRole__new_5(jr_str(jls_140969bffecd519c), jr_str(jls_cdf2f68079a050f5), 15, BasicUserRoleFactory__uget_MAXSESSIONTIME(this), BasicUserRoleFactory__uget_INACTIVITYTIMEOUT(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicUserRoleFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BasicUserRoleFactory__initFields(this)
    Return 0
End Function
Function BasicUserRoleFactory__new_0%()
    Local this%
    BasicUserRoleFactory__clinit()
    this = jnew(jcid_BasicUserRoleFactory, jsize_BasicUserRoleFactory)
    BasicUserRoleFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicUserRoleFactory__s_getInstance_0%()
    BasicUserRoleFactory__clinit()
    Return BasicUserRoleFactory__sget_instance()
    Return 0
    Return 0
End Function
; jstr jls_010ced30093e9a2a "WebManager"
; jstr jls_031ea2bfa399dba5 "OrderManager"
; jstr jls_140969bffecd519c "ViewEditor"
; jstr jls_2a8bc497dcbd835f "PaymentManager"
; jstr jls_2bf793b79de5b5ef "Web Manager"
; jstr jls_4174d69ec21cd193 "WizardUser"
; jstr jls_44a0bfafc21a1c7e "CustomerUser"
; jstr jls_48c2f5d250dc2904 "Order Manager"
; jstr jls_48eb3072514369ed "WholesaleUser"
; jstr jls_5bc60ecde7504983 "UserManager"
; jstr jls_687c52e502e11bed "User Manager"
; jstr jls_6b6fbebd8432c701 "Payment Manager"
; jstr jls_7b7bc2512ee1fedc "Administrator"
; jstr jls_85cdc138fa316e49 "Wizard User"
; jstr jls_88140b6243c4e01f "SubscriberUser"
; jstr jls_8e58cd87f299532b "Reviewer"
; jstr jls_9e66b5110db52042 "Subscriber User"
; jstr jls_a147da59e119a6d4 "Product Manager"
; jstr jls_ad5e65af334ab464 "Adjuster"
; jstr jls_bcf5a2b9757c85d0 "WorkFlow Editor"
; jstr jls_c6a6bfcb63c956c7 "Store Manager"
; jstr jls_ca3171037ebd669b "StoreManager"
; jstr jls_cdf2f68079a050f5 "View Editor"
; jstr jls_d1be377656960ed0 "Installer"
; jstr jls_ea9cf7e47ff33b2b "Shipping"
; jstr jls_f22d9ba39ab58d4c "Wholesale User"
; jstr jls_f5c9505173e6afdb "ProductManager"
; jstr jls_f64b282f1c08246d "Customer User"
; jstr jls_f79f77ea530f1435 "WorkFlowEditor"

