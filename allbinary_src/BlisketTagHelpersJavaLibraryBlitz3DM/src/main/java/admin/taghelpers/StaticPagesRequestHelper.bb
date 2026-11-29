; jpackage admin.taghelpers
; jclass StaticPagesRequestHelper extends AbContext implements TagHelperInterface
; jfield StaticPagesRequestHelper logUtil abeClientInformation request storeName searchParams xslFile
Global StaticPagesRequestHelper__sinit% = 0
Function StaticPagesRequestHelper__clinit%()
    If (StaticPagesRequestHelper__sinit <> 0) Then
        Return 0
    EndIf
    StaticPagesRequestHelper__sinit = 1
    AbContext__clinit()
    Return 0
    Return 0
End Function
Function StaticPagesRequestHelper__initFields%(this%)
    StaticPagesRequestHelper__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPagesRequestHelper__uset_abeClientInformation(this, ServiceClientInformationInterfaceFactory__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesRequestHelper__init_2%(this%, p_propertiesHashMap%, p_pageContext%)
    Local l_propertiesHashMap%, l_pageContext%
    l_propertiesHashMap = p_propertiesHashMap
    l_pageContext = p_pageContext
    AbContext__init_2(this, l_propertiesHashMap, l_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPagesRequestHelper__initFields(this)
    StaticPagesRequestHelper__uset_request(this, jm_getRequest_0(l_pageContext))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPagesRequestHelper__uset_xslFile(this, jm_get_1__hS(l_propertiesHashMap, jgetf_TEMPLATEFILENAME(TransformInfoData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_getFormData_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesRequestHelper__new_2%(p_propertiesHashMap%, p_pageContext%)
    Local this%
    StaticPagesRequestHelper__clinit()
    this = jnew(jcid_StaticPagesRequestHelper, jsize_StaticPagesRequestHelper)
    StaticPagesRequestHelper__init_2(this, p_propertiesHashMap, p_pageContext)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StaticPagesRequestHelper__m_getFormData_0%(this%)
    StaticPagesRequestHelper__uset_storeName(this, jm_getParameter_1__hS(StaticPagesRequestHelper__uget_request(this), jgetf_NAME(StoreFrontData__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    StaticPagesRequestHelper__uset_searchParams(this, SearchParams__new_1(StaticPagesRequestHelper__uget_request(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesRequestHelper__m_email_0%(this%)
    Local l_storeFrontInterface%, l_adminEmailSubject%, l_adminEmailTextBody%, l_adminBasicEmailInfo%
    Local l_storeAdminBasicEmailInfo%, l_storeAdminEmailInfo%, l_adminEmailInfo%, l_adminUserEmailEventHandler%
    Local l_storeAdminUserEmailEventHandler%, jt_0%, l_e%
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGING(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StaticPagesRequestHelper__uget_logUtil(this), jr_str(jls_64a4b147c10996b8), this, jr_str(jls_0c83f57c786a0b4a))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(StaticPagesRequestHelper__uget_storeName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_adminEmailSubject = jr_str(jls_8e9fccaa47fcd7b4)
        l_adminEmailTextBody = jr_concat(jr_str(jls_311425b715591824), StaticPagesRequestHelper__uget_storeName(this))
        l_adminBasicEmailInfo = AdminEmailInfo__new_2(l_adminEmailSubject, l_adminEmailTextBody)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeAdminBasicEmailInfo = StoreEmailInfo__new_3(l_storeFrontInterface, l_adminEmailSubject, l_adminEmailTextBody)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeAdminEmailInfo = EmailInfo__new_1(l_storeAdminBasicEmailInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_adminEmailInfo = EmailInfo__new_1(l_adminBasicEmailInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_adminUserEmailEventHandler = jm_getInstance_2__hOU(AdminUserEmailEventHandlerSingletons__s_getInstance_0(), StaticPagesRequestHelper__uget_abeClientInformation(this), UserEmailEventNameData__sget_STOREGENERATINGSTATICPAGES())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_storeAdminUserEmailEventHandler = jm_getInstance_3__hUOO(StoreAdminUserEmailEventHandlerSingletons__s_getInstance_0(), UserEmailEventNameData__sget_STOREGENERATINGSTATICPAGES(), StaticPagesRequestHelper__uget_abeClientInformation(this), l_storeFrontInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_receiveEmailInfo_2__hUO(l_storeAdminUserEmailEventHandler, UserEmailEventNameData__sget_STOREGENERATINGSTATICPAGES(), l_storeAdminEmailInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_receiveEmailInfo_2__hUO(l_adminUserEmailEventHandler, UserEmailEventNameData__sget_STOREGENERATINGSTATICPAGES(), l_adminEmailInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(StaticPagesRequestHelper__uget_logUtil(this), jgetf_FAILURE(StaticPagesRequestHelper__uget_commonStrings(this)), this, jr_str(jls_0c83f57c786a0b4a), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesRequestHelper__m_generateStaticPages_0%(this%)
    Local l_contentType%, l_searchRequest%, l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_contentType = jm_get_1__hO(AcceptableResponseGenerator__s_getInstance_0(), StaticPagesRequestHelper__uget_request(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_searchRequest = SearchRequest__new_6(0, StaticPagesRequestHelper__uget_searchParams(this), StaticPagesRequestHelper__uget_xslFile(this), l_contentType, jm_getPropertiesHashMap_0(this), jm_getPageContext_0(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jm_generateAll_1__hS(ProductListingFactory__s_getInstance_1__hO(l_searchRequest), StaticPagesRequestHelper__uget_storeName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_email_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StaticPagesRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_b8f29b67813d14d0))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_414711b5eb51f22a)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hUOSU(StaticPagesRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(StaticPagesRequestHelper__uget_commonStrings(this)), this, jr_str(jls_b8f29b67813d14d0), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function StaticPagesRequestHelper__m_makePublic_0%(this%)
    Local l_storeFrontInterface%, l_fromAbPath%, l_toAbPath%, l_success%, jt_0%, l_e%, l_error%
    Repeat
        l_storeFrontInterface = StoreFrontFactory__s_getInstance_1__hS(StaticPagesRequestHelper__uget_storeName(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_fromAbPath = AbPath__new_2(jr_concat(jm_getTestHtmlPath_0(l_storeFrontInterface), jm_getStaticPath_0(l_storeFrontInterface)), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_toAbPath = AbPath__new_2(jr_concat(jr_concat(jr_concat(URLGLOBALS__s_getWebappPath_0(), jm_getName_0(l_storeFrontInterface)), jgetf_SEPARATOR(AbPathData__s_getInstance_0())), jm_getStaticPath_0(l_storeFrontInterface)), jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_copy_2__hOO(FileUtil__s_getInstance_0(), l_fromAbPath, l_toAbPath)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_success = jr_str(jls_fd654a8393227dcd)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_putF_3__hSOS(StaticPagesRequestHelper__uget_logUtil(this), l_success, this, jr_str(jls_156b1054dd33dc63))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_success
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        l_error = jr_str(jls_e42823f45ab6e402)
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hUOSU(StaticPagesRequestHelper__uget_logUtil(this), jgetf_EXCEPTION(StaticPagesRequestHelper__uget_commonStrings(this)), this, jr_str(jls_156b1054dd33dc63), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return l_error
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0c83f57c786a0b4a "email"
; jstr jls_156b1054dd33dc63 "makePublic()"
; jstr jls_311425b715591824 "Generated static pages for store: "
; jstr jls_414711b5eb51f22a "Failed to generate staticpages table"
; jstr jls_64a4b147c10996b8 "Generated Static Pages Notification Email"
; jstr jls_8e9fccaa47fcd7b4 "Generated Static Pages Email Notification"
; jstr jls_b8f29b67813d14d0 "generateStaticPages()"
; jstr jls_e42823f45ab6e402 "Failed to makePublic"
; jstr jls_fd654a8393227dcd "Made Public"

