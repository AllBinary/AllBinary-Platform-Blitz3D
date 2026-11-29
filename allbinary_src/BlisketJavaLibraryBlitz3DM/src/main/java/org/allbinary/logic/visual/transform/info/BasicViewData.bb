; jpackage org.allbinary.logic.visual.transform.info
; jclass BasicViewData extends Object
; jfield BasicViewData GENERICDIR USERDIR ADDRESSDIR BILLINGADDRESSDIR SHIPPINGADDRESSDIR COMMERCEDIR INVENTORYDIR BASKETDIR ITEMDIR MONEYDIR SHIPPINGDIR ORDERDIR ORDEREMAILDIR ORDERHISTORYDIR ORDERREVIEWDIR PAYMENTDIR GENERATIONDIR PRODUCTSDIR IGNOREXMLXSL REVIEWORDERVIEWXSL ORDERVIEWXSL INVENTORYXSL BASKETXSL CHECKOUTBASKETXSL MINIBASKETXSL BILLINGADDRESSCHANGEFORMXSL BILLINGADDRESSINPUTFORMXSL BILLINGADDRESSVIEWXSL SHIPPINGADDRESSCHANGEFORMXSL SHIPPINGADDRESSINPUTFORMXSL SHIPPINGADDRESSVIEWXSL NEWTAXADDRESSXSL EDITTAXADDRESSXSL SHIPPINGMETHODSXSL ORDERCUSTOMEREMAILVIEWXSL ORDERMANAGEREMAILVIEWXSL EDITCUSTOMERXSL ORDERHISTORYXSL PAYMENTVIEWXSL SUMMARYXSL PAYMENTGATEWAYOPTIONSXSL MAKEPAYMENTVIEWXSL
Global BasicViewData__sinit% = 0
Global BasicViewData__sv_instance% = 0
Function BasicViewData__sget_instance%()
    BasicViewData__clinit()
    Return BasicViewData__sv_instance
    Return 0
End Function
Function BasicViewData__sset_instance%(v%)
    BasicViewData__clinit()
    BasicViewData__sv_instance = v
    Return v
    Return 0
End Function
Function BasicViewData__clinit%()
    If (BasicViewData__sinit <> 0) Then
        Return 0
    EndIf
    BasicViewData__sinit = 1
    Object__clinit()
    BasicViewData__sv_instance = BasicViewData__new_0()
    Return 0
    Return 0
End Function
Function BasicViewData__initFields%(this%)
    BasicViewData__uset_GENERICDIR(this, jr_str(jls_6646d5d5edc224bb))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_USERDIR(this, jr_concat(BasicViewData__uget_GENERICDIR(this), jr_str(jls_111cd2f11cffd6d6)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_ADDRESSDIR(this, jr_concat(BasicViewData__uget_USERDIR(this), jr_str(jls_7c4da566fc26790d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_BILLINGADDRESSDIR(this, jr_concat(BasicViewData__uget_ADDRESSDIR(this), jr_str(jls_dc711423e6bfc8a4)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_SHIPPINGADDRESSDIR(this, jr_concat(BasicViewData__uget_ADDRESSDIR(this), jr_str(jls_f7b8216603f29273)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_COMMERCEDIR(this, jr_concat(BasicViewData__uget_USERDIR(this), jr_str(jls_28bda12b2c4629e2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_INVENTORYDIR(this, jr_concat(BasicViewData__uget_COMMERCEDIR(this), jr_str(jls_78c24695d220930e)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_BASKETDIR(this, jr_concat(BasicViewData__uget_INVENTORYDIR(this), jr_str(jls_2bdf147a4dbb7e6b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_ITEMDIR(this, jr_concat(BasicViewData__uget_INVENTORYDIR(this), jr_str(jls_54e0886021cf7d10)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_MONEYDIR(this, jr_concat(BasicViewData__uget_COMMERCEDIR(this), jr_str(jls_2b766faeea79b35f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_SHIPPINGDIR(this, jr_concat(BasicViewData__uget_COMMERCEDIR(this), jr_str(jls_f7b8216603f29273)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_ORDERDIR(this, jr_concat(BasicViewData__uget_INVENTORYDIR(this), jr_str(jls_8ac10b4d0c3d0c7f)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_ORDEREMAILDIR(this, jr_concat(BasicViewData__uget_ORDERDIR(this), jr_str(jls_1ac69099273185b8)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_ORDERHISTORYDIR(this, jr_concat(BasicViewData__uget_ORDERDIR(this), jr_str(jls_3280939c46ccbacf)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_ORDERREVIEWDIR(this, jr_concat(BasicViewData__uget_ORDERDIR(this), jr_str(jls_d13acb3f48e6aaa8)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_PAYMENTDIR(this, jr_concat(BasicViewData__uget_MONEYDIR(this), jr_str(jls_52e5090805c5053b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_GENERATIONDIR(this, jr_concat(BasicViewData__uget_GENERICDIR(this), jr_str(jls_616be0602f6a7029)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_PRODUCTSDIR(this, jr_concat(BasicViewData__uget_GENERICDIR(this), jr_str(jls_918a83004abdf46c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_IGNOREXMLXSL(this, jr_concat(BasicViewData__uget_GENERICDIR(this), jr_str(jls_4bca7a8009e352ba)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_REVIEWORDERVIEWXSL(this, jr_concat(BasicViewData__uget_ORDERREVIEWDIR(this), jr_str(jls_2ee36a4393665eda)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_ORDERVIEWXSL(this, BasicViewData__uget_REVIEWORDERVIEWXSL(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_INVENTORYXSL(this, jr_concat(BasicViewData__uget_INVENTORYDIR(this), jr_str(jls_5b70e46d3d1d45e5)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_BASKETXSL(this, jr_concat(BasicViewData__uget_BASKETDIR(this), jr_str(jls_1bf16c897e6670d9)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_CHECKOUTBASKETXSL(this, jr_concat(BasicViewData__uget_BASKETDIR(this), jr_str(jls_3cb693f10c05610c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_MINIBASKETXSL(this, jr_concat(BasicViewData__uget_BASKETDIR(this), jr_str(jls_a31e8afc4662a64c)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_BILLINGADDRESSCHANGEFORMXSL(this, jr_concat(BasicViewData__uget_BILLINGADDRESSDIR(this), jr_str(jls_cbf140ddb2eac20b)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_BILLINGADDRESSINPUTFORMXSL(this, jr_concat(BasicViewData__uget_BILLINGADDRESSDIR(this), jr_str(jls_2abad70857399b49)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_BILLINGADDRESSVIEWXSL(this, jr_concat(BasicViewData__uget_BILLINGADDRESSDIR(this), jr_str(jls_3e0b9c7edc5ce2a1)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_SHIPPINGADDRESSCHANGEFORMXSL(this, jr_concat(BasicViewData__uget_SHIPPINGADDRESSDIR(this), jr_str(jls_7116439a7caa2c44)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_SHIPPINGADDRESSINPUTFORMXSL(this, jr_concat(BasicViewData__uget_SHIPPINGADDRESSDIR(this), jr_str(jls_b838027e97249e64)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_SHIPPINGADDRESSVIEWXSL(this, jr_concat(BasicViewData__uget_SHIPPINGADDRESSDIR(this), jr_str(jls_3bb6301369b8f065)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_NEWTAXADDRESSXSL(this, jr_concat(BasicViewData__uget_SHIPPINGADDRESSDIR(this), jr_str(jls_80efe1bb52ac95f2)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_EDITTAXADDRESSXSL(this, jr_concat(BasicViewData__uget_SHIPPINGADDRESSDIR(this), jr_str(jls_75ce8308b9a95efa)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_SHIPPINGMETHODSXSL(this, jr_concat(BasicViewData__uget_SHIPPINGDIR(this), jr_str(jls_025acc1faf740255)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_ORDERCUSTOMEREMAILVIEWXSL(this, jr_concat(BasicViewData__uget_ORDEREMAILDIR(this), jr_str(jls_044c8ce6f09055cc)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_ORDERMANAGEREMAILVIEWXSL(this, jr_concat(BasicViewData__uget_ORDEREMAILDIR(this), jr_str(jls_af6904dce92a61da)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_EDITCUSTOMERXSL(this, jr_concat(BasicViewData__uget_USERDIR(this), jr_str(jls_f8e427b3d6245420)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_ORDERHISTORYXSL(this, jr_concat(BasicViewData__uget_ORDERHISTORYDIR(this), jr_str(jls_dbc70792dbd09a6d)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_PAYMENTVIEWXSL(this, jr_concat(BasicViewData__uget_PAYMENTDIR(this), jr_str(jls_e53755f7a3e75d19)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_SUMMARYXSL(this, jr_concat(BasicViewData__uget_ITEMDIR(this), jr_str(jls_b5f4107402804383)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_PAYMENTGATEWAYOPTIONSXSL(this, jr_concat(BasicViewData__uget_PAYMENTDIR(this), jr_str(jls_36a00aa306105fa7)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__uset_MAKEPAYMENTVIEWXSL(this, jr_concat(jr_concat(BasicViewData__uget_PAYMENTDIR(this), jr_str(jls_b9c57f705c9f7f46)), jr_str(jls_64841f578646a542)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicViewData__s_getInstance_0%()
    BasicViewData__clinit()
    Return BasicViewData__sget_instance()
    Return 0
    Return 0
End Function
Function BasicViewData__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicViewData__initFields(this)
    Return 0
    Return 0
End Function
Function BasicViewData__new_0%()
    Local this%
    BasicViewData__clinit()
    this = jnew(jcid_BasicViewData, jsize_BasicViewData)
    BasicViewData__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
; jstr jls_025acc1faf740255 "shippingMethods.xsl"
; jstr jls_044c8ce6f09055cc "orderCustomerEmailView.xsl"
; jstr jls_111cd2f11cffd6d6 "user/"
; jstr jls_1ac69099273185b8 "email/"
; jstr jls_1bf16c897e6670d9 "basket.xsl"
; jstr jls_28bda12b2c4629e2 "commerce/"
; jstr jls_2abad70857399b49 "billingAddressInputForm.xsl"
; jstr jls_2b766faeea79b35f "money/"
; jstr jls_2bdf147a4dbb7e6b "basket/"
; jstr jls_2ee36a4393665eda "reviewOrderView.xsl"
; jstr jls_3280939c46ccbacf "history/"
; jstr jls_36a00aa306105fa7 "paymentGatewayOptions.xsl"
; jstr jls_3bb6301369b8f065 "shippingAddressView.xsl"
; jstr jls_3cb693f10c05610c "staticBasket.xsl"
; jstr jls_3e0b9c7edc5ce2a1 "billingAddressView.xsl"
; jstr jls_4bca7a8009e352ba "ignoreXmlView.xsl"
; jstr jls_52e5090805c5053b "payment/"
; jstr jls_54e0886021cf7d10 "item/"
; jstr jls_5b70e46d3d1d45e5 "inventory.xsl"
; jstr jls_616be0602f6a7029 "generation/"
; jstr jls_64841f578646a542 "makePayment.xsl"
; jstr jls_6646d5d5edc224bb "generic/"
; jstr jls_7116439a7caa2c44 "shippingAddressChangeForm.xsl"
; jstr jls_75ce8308b9a95efa "editTaxAddressView.xsl"
; jstr jls_78c24695d220930e "inventory/"
; jstr jls_7c4da566fc26790d "address/"
; jstr jls_80efe1bb52ac95f2 "newTaxAddressView.xsl"
; jstr jls_8ac10b4d0c3d0c7f "order/"
; jstr jls_918a83004abdf46c "products/"
; jstr jls_a31e8afc4662a64c "miniBasket.xsl"
; jstr jls_af6904dce92a61da "orderManagerEmailView.xsl"
; jstr jls_b5f4107402804383 "summary/summary.xsl"
; jstr jls_b838027e97249e64 "shippingAddressInputForm.xsl"
; jstr jls_b9c57f705c9f7f46 "invoice/"
; jstr jls_cbf140ddb2eac20b "billingAddressChangeForm.xsl"
; jstr jls_d13acb3f48e6aaa8 "review/"
; jstr jls_dbc70792dbd09a6d "orderHistory.xsl"
; jstr jls_dc711423e6bfc8a4 "billing/"
; jstr jls_e53755f7a3e75d19 "paymentView.xsl"
; jstr jls_f7b8216603f29273 "shipping/"
; jstr jls_f8e427b3d6245420 "editCustomerInputForm.xsl"

