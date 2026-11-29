; jpackage org.allbinary.business.user.quoterequest
; jclass QuoteRequest extends Object
; jfield QuoteRequest logUtil commonStrings id userName projectInfo userComments budget timeFrame comments
Global QuoteRequest__sinit% = 0
Function QuoteRequest__clinit%()
    If (QuoteRequest__sinit <> 0) Then
        Return 0
    EndIf
    QuoteRequest__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function QuoteRequest__initFields%(this%)
    QuoteRequest__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequest__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequest__init_2%(this%, p_userName%, p_request%)
    Local l_userName%, l_request%, l_quoteRequestData%
    l_userName = p_userName
    l_request = p_request
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequest__initFields(this)
    l_quoteRequestData = QuoteRequestData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequest__uset_id(this, jm_getNext_0(QuoteRequestIdGenerator__new_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserName_1__hS(this, l_userName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setProjectInfo_1__hO(this, jm_getParameter_1__hS(l_request, jgetf_PROJECT_INFO(l_quoteRequestData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserComments_1__hO(this, jm_getParameter_1__hS(l_request, jgetf_CUSTOMER_COMMENTS(l_quoteRequestData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBudget_1__hO(this, jm_getParameter_1__hS(l_request, jgetf_BUDGET(l_quoteRequestData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTimeFrame_1__hO(this, jm_getParameter_1__hS(l_request, jgetf_TIMEFRAME(l_quoteRequestData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setComments_1__hO(this, jm_getParameter_1__hS(l_request, jgetf_COMMENTS(l_quoteRequestData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(QuoteRequest__uget_logUtil(this), jr_concat(jr_str(jls_7fda8f84c5ad3839), jr_strOf(jm_toHashMap_0(this))), this, jgetf_CONSTRUCTOR(QuoteRequest__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequest__new_2%(p_userName%, p_request%)
    Local this%
    QuoteRequest__clinit()
    this = jnew(jcid_QuoteRequest, jsize_QuoteRequest)
    QuoteRequest__init_2(this, p_userName, p_request)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function QuoteRequest__init_1%(this%, p_hashMap%)
    Local l_hashMap%, l_quoteRequestData%
    l_hashMap = p_hashMap
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequest__initFields(this)
    l_quoteRequestData = QuoteRequestData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    QuoteRequest__uset_id(this, jm_get_1__hS(l_hashMap, jgetf_ID(l_quoteRequestData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserName_1__hO(this, jm_get_1__hS(l_hashMap, UserData__sget_USERNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setProjectInfo_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_PROJECT_INFO(l_quoteRequestData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setUserComments_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_CUSTOMER_COMMENTS(l_quoteRequestData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setBudget_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_BUDGET(l_quoteRequestData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setTimeFrame_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_TIMEFRAME(l_quoteRequestData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setComments_1__hO(this, jm_get_1__hS(l_hashMap, jgetf_COMMENTS(l_quoteRequestData)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPER(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
        jm_putF_3__hSOS(QuoteRequest__uget_logUtil(this), jr_concat(jr_str(jls_7fda8f84c5ad3839), jr_strOf(jm_toHashMap_0(this))), this, jgetf_CONSTRUCTOR(QuoteRequest__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequest__new_1%(p_hashMap%)
    Local this%
    QuoteRequest__clinit()
    this = jnew(jcid_QuoteRequest, jsize_QuoteRequest)
    QuoteRequest__init_1(this, p_hashMap)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function QuoteRequest__m_isValid_0%(this%)
    Local l_valid%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%, jt_10%
    Local jt_11%, jt_12%, l_e%
    Repeat
        l_valid = 1
        jt_0 = (QuoteRequest__uget_userName(this) = 0)
        If Not jt_0 Then
            jt_0 = (jm_length_0(QuoteRequest__uget_userName(this)) < 4)
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jm_length_0(QuoteRequest__uget_userName(this)) > 250)
        EndIf
        If jt_1 Then
            l_valid = 0
        EndIf
        jt_2 = (QuoteRequest__uget_projectInfo(this) = 0)
        If Not jt_2 Then
            jt_2 = (jm_length_0(QuoteRequest__uget_projectInfo(this)) < 0)
        EndIf
        jt_3 = jt_2
        If Not jt_3 Then
            jt_3 = (jm_length_0(QuoteRequest__uget_projectInfo(this)) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_3 Then
            l_valid = 0
        EndIf
        jt_4 = (QuoteRequest__uget_userComments(this) = 0)
        If Not jt_4 Then
            jt_4 = (jm_length_0(QuoteRequest__uget_userComments(this)) < 0)
        EndIf
        jt_5 = jt_4
        If Not jt_5 Then
            jt_5 = (jm_length_0(QuoteRequest__uget_userComments(this)) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_5 Then
            l_valid = 0
        EndIf
        jt_6 = (QuoteRequest__uget_budget(this) = 0)
        If Not jt_6 Then
            jt_6 = (jm_length_0(QuoteRequest__uget_budget(this)) < 0)
        EndIf
        jt_7 = jt_6
        If Not jt_7 Then
            jt_7 = (jm_length_0(QuoteRequest__uget_budget(this)) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_7 Then
            l_valid = 0
        EndIf
        jt_8 = (QuoteRequest__uget_timeFrame(this) = 0)
        If Not jt_8 Then
            jt_8 = (jm_length_0(QuoteRequest__uget_timeFrame(this)) < 0)
        EndIf
        jt_9 = jt_8
        If Not jt_9 Then
            jt_9 = (jm_length_0(QuoteRequest__uget_timeFrame(this)) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_9 Then
            l_valid = 0
        EndIf
        jt_10 = (QuoteRequest__uget_comments(this) = 0)
        If Not jt_10 Then
            jt_10 = (jm_length_0(QuoteRequest__uget_comments(this)) < 0)
        EndIf
        jt_11 = jt_10
        If Not jt_11 Then
            jt_11 = (jm_length_0(QuoteRequest__uget_comments(this)) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_11 Then
            l_valid = 0
        EndIf
        Return l_valid
        Exit
    Forever
    jt_12 = (jexc <> 0)
    If jt_12 Then
        jt_12 = (jr_catch(jcid_Exception))
    EndIf
    If jt_12 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(QuoteRequest__uget_logUtil(this), jr_str(jls_cf4fe4ac1f89af91), this, jgetf_IS_VALID(QuoteRequest__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return 0
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequest__m_validationInfo_0%(this%)
    Local l_stringBuffer%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, jt_5%, jt_6%, jt_7%, jt_8%, jt_9%
    Local jt_10%, jt_11%, jt_12%, l_e%
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (QuoteRequest__uget_userName(this) = 0)
        If Not jt_0 Then
            jt_0 = (jm_length_0(QuoteRequest__uget_userName(this)) < 4)
        EndIf
        jt_1 = jt_0
        If Not jt_1 Then
            jt_1 = (jm_length_0(QuoteRequest__uget_userName(this)) > 250)
        EndIf
        If jt_1 Then
            jm_append_1__hS(l_stringBuffer, jr_str(jls_1d10cadd4e034cd6))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_2 = (QuoteRequest__uget_projectInfo(this) = 0)
        If Not jt_2 Then
            jt_2 = (jm_length_0(QuoteRequest__uget_projectInfo(this)) < 0)
        EndIf
        jt_3 = jt_2
        If Not jt_3 Then
            jt_3 = (jm_length_0(QuoteRequest__uget_projectInfo(this)) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_3 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_723e64d206ca8f36), jr_strOfLong(AbSqlData__sget_MAXBLOB())), jr_str(jls_de02f9544126307c)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_4 = (QuoteRequest__uget_userComments(this) = 0)
        If Not jt_4 Then
            jt_4 = (jm_length_0(QuoteRequest__uget_userComments(this)) < 0)
        EndIf
        jt_5 = jt_4
        If Not jt_5 Then
            jt_5 = (jm_length_0(QuoteRequest__uget_userComments(this)) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_5 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_c78238e13469faf4), jr_strOfLong(AbSqlData__sget_MAXBLOB())), jr_str(jls_de02f9544126307c)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_6 = (QuoteRequest__uget_budget(this) = 0)
        If Not jt_6 Then
            jt_6 = (jm_length_0(QuoteRequest__uget_budget(this)) < 0)
        EndIf
        jt_7 = jt_6
        If Not jt_7 Then
            jt_7 = (jm_length_0(QuoteRequest__uget_budget(this)) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_7 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_c446ab52657a6f5d), jr_strOfLong(AbSqlData__sget_MAXBLOB())), jr_str(jls_de02f9544126307c)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_8 = (QuoteRequest__uget_timeFrame(this) = 0)
        If Not jt_8 Then
            jt_8 = (jm_length_0(QuoteRequest__uget_timeFrame(this)) < 0)
        EndIf
        jt_9 = jt_8
        If Not jt_9 Then
            jt_9 = (jm_length_0(QuoteRequest__uget_timeFrame(this)) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_9 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_a7e33cb34e20cde1), jr_strOfLong(AbSqlData__sget_MAXBLOB())), jr_str(jls_de02f9544126307c)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_10 = (QuoteRequest__uget_comments(this) = 0)
        If Not jt_10 Then
            jt_10 = (jm_length_0(QuoteRequest__uget_comments(this)) < 0)
        EndIf
        jt_11 = jt_10
        If Not jt_11 Then
            jt_11 = (jm_length_0(QuoteRequest__uget_comments(this)) > AbSqlData__sget_MAXBLOB())
        EndIf
        If jt_11 Then
            jm_append_1__hS(l_stringBuffer, jr_concat(jr_concat(jr_str(jls_3b712eb4b48e3010), jr_strOfLong(AbSqlData__sget_MAXBLOB())), jr_str(jls_de02f9544126307c)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jm_toString_0(l_stringBuffer)
        Exit
    Forever
    jt_12 = (jexc <> 0)
    If jt_12 Then
        jt_12 = (jr_catch(jcid_Exception))
    EndIf
    If jt_12 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_SQLTAGSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(QuoteRequest__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_ecb5124b1671ae89)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequest__m_toVector_0%(this%)
    Local l_values%, l_calendar%, l_time%
    l_values = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, QuoteRequest__uget_id(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, QuoteRequest__uget_userName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, QuoteRequest__uget_projectInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, QuoteRequest__uget_userComments(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, QuoteRequest__uget_budget(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, QuoteRequest__uget_timeFrame(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, QuoteRequest__uget_comments(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hS(l_values, l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_values
    Return 0
    Return 0
End Function
Function QuoteRequest__m_toHashMap_0%(this%)
    Local l_quoteRequestData%, l_values%, l_calendar%, l_time%
    l_quoteRequestData = QuoteRequestData__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_values = jm_createHashMap_0(StdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, UserData__sget_USERNAME(), QuoteRequest__uget_userName(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_PROJECT_INFO(l_quoteRequestData), QuoteRequest__uget_projectInfo(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_CUSTOMER_COMMENTS(l_quoteRequestData), QuoteRequest__uget_userComments(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_BUDGET(l_quoteRequestData), QuoteRequest__uget_budget(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_TIMEFRAME(l_quoteRequestData), QuoteRequest__uget_timeFrame(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_COMMENTS(l_quoteRequestData), QuoteRequest__uget_comments(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_calendar = Calendar__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_time = jr_newString1(jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(l_values, jgetf_LASTMODIFIED(EntryData__s_getInstance_0()), l_time)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_values
    Return 0
    Return 0
End Function
Function QuoteRequest__m_setUserName_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    QuoteRequest__uset_userName(this, l_value)
    Return 0
    Return 0
End Function
Function QuoteRequest__m_setProjectInfo_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    QuoteRequest__uset_projectInfo(this, l_value)
    Return 0
    Return 0
End Function
Function QuoteRequest__m_setUserComments_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    QuoteRequest__uset_userComments(this, l_value)
    Return 0
    Return 0
End Function
Function QuoteRequest__m_setBudget_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    QuoteRequest__uset_budget(this, l_value)
    Return 0
    Return 0
End Function
Function QuoteRequest__m_setTimeFrame_1__pS%(this%, p_value%)
    Local l_value%
    l_value = p_value
    QuoteRequest__uset_timeFrame(this, l_value)
    Return 0
    Return 0
End Function
Function QuoteRequest__m_setComments_1__pS%(this%, p_value%)
    Local l_value%, l_stringUtil%
    l_value = p_value
    QuoteRequest__uset_comments(this, l_value)
    l_stringUtil = StringUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (QuoteRequest__uget_comments(this) = 0) Then
        QuoteRequest__uset_comments(this, jgetf_EMPTY_STRING(l_stringUtil))
    EndIf
    Return 0
    Return 0
End Function
Function QuoteRequest__m_getUserName_0%(this%)
    Return QuoteRequest__uget_userName(this)
    Return 0
    Return 0
End Function
Function QuoteRequest__m_getProjectInfo_0%(this%)
    Return QuoteRequest__uget_projectInfo(this)
    Return 0
    Return 0
End Function
Function QuoteRequest__m_getUserComments_0%(this%)
    Return QuoteRequest__uget_userComments(this)
    Return 0
    Return 0
End Function
Function QuoteRequest__m_getBudget_0%(this%)
    Return QuoteRequest__uget_budget(this)
    Return 0
    Return 0
End Function
Function QuoteRequest__m_getTimeFrame_0%(this%)
    Return QuoteRequest__uget_timeFrame(this)
    Return 0
    Return 0
End Function
Function QuoteRequest__m_getComments_0%(this%)
    Return QuoteRequest__uget_comments(this)
    Return 0
    Return 0
End Function
; jstr jls_1d10cadd4e034cd6 "Please enter a User Name with more than 4 characters.<br>"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_3b712eb4b48e3010 "Please enter comments with less than "
; jstr jls_723e64d206ca8f36 "Please enter Project Info with less than "
; jstr jls_7fda8f84c5ad3839 "Created with: "
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_a7e33cb34e20cde1 "Please enter time frame with less than "
; jstr jls_c446ab52657a6f5d "Please enter Budget with less than "
; jstr jls_c78238e13469faf4 "Please enter User Comments with less than "
; jstr jls_cf4fe4ac1f89af91 "Failed to validate form"
; jstr jls_de02f9544126307c " characters.<br>"
; jstr jls_ecb5124b1671ae89 "Error Validating Form"

