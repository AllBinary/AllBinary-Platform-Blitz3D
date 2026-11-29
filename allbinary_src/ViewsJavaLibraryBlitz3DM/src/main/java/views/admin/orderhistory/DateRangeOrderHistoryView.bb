; jpackage views.admin.orderhistory
; jclass DateRangeOrderHistoryView extends HttpStoreComponentView implements ValidationComponentInterface DomNodeInterface
; jfield DateRangeOrderHistoryView logUtil VIEWALLORDERS VIEWORDERSINLASTHOUR VIEWORDERSINLASTDAY VIEWORDERSINLASTWEEK VIEWORDERSINLAST30DAYS request shipped partiallyShipped processing preprocessing cancelled dateType toDate fromDate fromYear fromMonth fromDay fromHour toYear toMonth toDay toHour command ON MAXLEN
Global DateRangeOrderHistoryView__sinit% = 0
Function DateRangeOrderHistoryView__clinit%()
    If (DateRangeOrderHistoryView__sinit <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__sinit = 1
    HttpStoreComponentView__clinit()
    Return 0
    Return 0
End Function
Function DateRangeOrderHistoryView__initFields%(this%)
    DateRangeOrderHistoryView__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_VIEWALLORDERS(this, jr_str(jls_d8d7ad6abfd08c27))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_VIEWORDERSINLASTHOUR(this, jr_str(jls_1ab115f0eca10e28))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_VIEWORDERSINLASTDAY(this, jr_str(jls_8b4a6d5f190c1441))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_VIEWORDERSINLASTWEEK(this, jr_str(jls_10a4eaa11191fab0))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_VIEWORDERSINLAST30DAYS(this, jr_str(jls_9c680defe5574c83))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_ON(this, jr_str(jls_ed2b5c0139cec8ad))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_MAXLEN(this, 15)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DateRangeOrderHistoryView__init_1%(this%, p_transformInfoInterface%)
    Local l_transformInfoInterface%
    l_transformInfoInterface = p_transformInfoInterface
    HttpStoreComponentView__init_1(this, l_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__initFields(this)
    DateRangeOrderHistoryView__uset_request(this, jm_getRequest_0(jm_getPageContext_0(this)))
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
Function DateRangeOrderHistoryView__new_1%(p_transformInfoInterface%)
    Local this%
    DateRangeOrderHistoryView__clinit()
    this = jnew(jcid_DateRangeOrderHistoryView, jsize_DateRangeOrderHistoryView)
    DateRangeOrderHistoryView__init_1(this, p_transformInfoInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DateRangeOrderHistoryView__m_getFormData_0%(this%)
    DateRangeOrderHistoryView__uset_dateType(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_DATETYPE()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_preprocessing(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_PREPROCESSINGNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_shipped(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_SHIPPEDNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_partiallyShipped(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_PARTIALLYSHIPPEDNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_processing(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_PROCESSINGNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_cancelled(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_CANCELLEDNAME()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_fromYear(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_FROMYEAR()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_fromMonth(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_FROMMONTH()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_fromDay(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_FROMDAY()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_fromHour(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_FROMHOUR()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_toYear(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_TOYEAR()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_toMonth(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_TOMONTH()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_toDay(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_TODAY()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_toHour(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), OrderHistoryData__sget_TOHOUR()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    DateRangeOrderHistoryView__uset_command(this, jm_getParameter_1__hS(DateRangeOrderHistoryView__uget_request(this), GLOBALS2__sget_ADMINCOMMAND()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DateRangeOrderHistoryView__m_addDomNodeInterfaces_0%(this%)
    jm_addDomNodeInterface_1__hO(this, this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DateRangeOrderHistoryView__m_view_0%(this%)
    Local jt_0%, l_e%
    Repeat
        jm_addDomNodeInterfaces_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Return HttpStoreComponentView__m_view_0(this)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_TAGHELPERERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(DateRangeOrderHistoryView__uget_logUtil(this), jgetf_EXCEPTION(DateRangeOrderHistoryView__uget_commonStrings(this)), this, jr_str(jls_e7d89f033c027be4), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DateRangeOrderHistoryView__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_stringBuffer%, l_node%, jt_0%, l_orderHistoryVector%, l_size%, l_index%
    Local jfirst_N77399%, l_orderHistory%, jt_1%, jfirst_N77901%, jt_2%, jfirst_N78399%, jt_3%
    Local jfirst_N78897%, jt_4%, jfirst_N79395%, jt_5%, l_e%
    l_document = p_document
    Repeat
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_376c36e99672acd9))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, DateRangeOrderHistoryView__uget_fromDate(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_fb4dc5e41f85b695))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, DateRangeOrderHistoryView__uget_toDate(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_5f29e31412127f56))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(DateRangeOrderHistoryView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jr_str(jls_1bda80f2be4d3658))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_node = jm_createElement_1__hS(l_document, OrderData__sget_ORDERS())
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_0 = (DateRangeOrderHistoryView__uget_preprocessing(this) <> 0)
        If jt_0 Then
            jt_0 = (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_preprocessing(this), DateRangeOrderHistoryView__uget_ON(this)) = 0)
        EndIf
        If jt_0 Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(DateRangeOrderHistoryView__uget_logUtil(this), jr_str(jls_23e59c124015fec2), this, jr_str(jls_9bed7bde36131d90))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_orderHistoryVector = jm_getOrders_3__hSSS(OrderHistoryEntityFactory__s_getInstance_0(), OrderHistoryData__sget_PREPROCESSING(), DateRangeOrderHistoryView__uget_fromDate(this), DateRangeOrderHistoryView__uget_toDate(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_size_0(l_orderHistoryVector)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 0
            jfirst_N77399 = 1
            Repeat
                If (Not jfirst_N77399) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N77399 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_orderHistory = jm_get_1__hI(l_orderHistoryVector, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_orderHistory, l_document))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_1 = (DateRangeOrderHistoryView__uget_shipped(this) <> 0)
        If jt_1 Then
            jt_1 = (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_shipped(this), DateRangeOrderHistoryView__uget_ON(this)) = 0)
        EndIf
        If jt_1 Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(DateRangeOrderHistoryView__uget_logUtil(this), jr_str(jls_7de315f2cb4f7c4f), this, jr_str(jls_9bed7bde36131d90))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_orderHistoryVector = jm_getOrders_3__hSSS(OrderHistoryEntityFactory__s_getInstance_0(), OrderHistoryData__sget_SHIPPED(), DateRangeOrderHistoryView__uget_fromDate(this), DateRangeOrderHistoryView__uget_toDate(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_size_0(l_orderHistoryVector)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 0
            jfirst_N77901 = 1
            Repeat
                If (Not jfirst_N77901) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N77901 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_orderHistory = jm_get_1__hI(l_orderHistoryVector, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_orderHistory, l_document))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_2 = (DateRangeOrderHistoryView__uget_partiallyShipped(this) <> 0)
        If jt_2 Then
            jt_2 = (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_partiallyShipped(this), DateRangeOrderHistoryView__uget_ON(this)) = 0)
        EndIf
        If jt_2 Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(DateRangeOrderHistoryView__uget_logUtil(this), jr_str(jls_21756e85c3b094cd), this, jr_str(jls_a4e49ef66b076555))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_orderHistoryVector = jm_getOrders_3__hSSS(OrderHistoryEntityFactory__s_getInstance_0(), OrderHistoryData__sget_PARTIALLYSHIPPED(), DateRangeOrderHistoryView__uget_fromDate(this), DateRangeOrderHistoryView__uget_toDate(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_size_0(l_orderHistoryVector)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 0
            jfirst_N78399 = 1
            Repeat
                If (Not jfirst_N78399) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N78399 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_orderHistory = jm_get_1__hI(l_orderHistoryVector, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_orderHistory, l_document))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_3 = (DateRangeOrderHistoryView__uget_processing(this) <> 0)
        If jt_3 Then
            jt_3 = (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_processing(this), DateRangeOrderHistoryView__uget_ON(this)) = 0)
        EndIf
        If jt_3 Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(DateRangeOrderHistoryView__uget_logUtil(this), jr_str(jls_645b9a206da9e882), this, jr_str(jls_9bed7bde36131d90))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_orderHistoryVector = jm_getOrders_3__hSSS(OrderHistoryEntityFactory__s_getInstance_0(), OrderHistoryData__sget_PROCESSING(), DateRangeOrderHistoryView__uget_fromDate(this), DateRangeOrderHistoryView__uget_toDate(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_size_0(l_orderHistoryVector)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 0
            jfirst_N78897 = 1
            Repeat
                If (Not jfirst_N78897) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N78897 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_orderHistory = jm_get_1__hI(l_orderHistoryVector, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_orderHistory, l_document))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_4 = (DateRangeOrderHistoryView__uget_cancelled(this) <> 0)
        If jt_4 Then
            jt_4 = (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_cancelled(this), DateRangeOrderHistoryView__uget_ON(this)) = 0)
        EndIf
        If jt_4 Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(DateRangeOrderHistoryView__uget_logUtil(this), jr_str(jls_8e4c2c036312a624), this, jr_str(jls_1bda80f2be4d3658))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            l_orderHistoryVector = jm_getOrders_3__hSSS(OrderHistoryEntityFactory__s_getInstance_0(), OrderHistoryData__sget_CANCELLED(), DateRangeOrderHistoryView__uget_fromDate(this), DateRangeOrderHistoryView__uget_toDate(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_size_0(l_orderHistoryVector)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 0
            jfirst_N79395 = 1
            Repeat
                If (Not jfirst_N79395) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N79395 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_orderHistory = jm_get_1__hI(l_orderHistoryVector, l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_appendChild_1__hU(l_node, jm_toXmlNode_1__hO(l_orderHistory, l_document))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, OrderHistoryData__sget_PREPROCESSINGNAME(), OrderHistoryData__sget_PREPROCESSING()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, OrderHistoryData__sget_PROCESSINGNAME(), OrderHistoryData__sget_PROCESSING()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, OrderHistoryData__sget_CANCELLEDNAME(), OrderHistoryData__sget_CANCELLED()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, OrderHistoryData__sget_PARTIALLYSHIPPEDNAME(), OrderHistoryData__sget_PARTIALLYSHIPPED()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSS(l_document, OrderHistoryData__sget_SHIPPEDNAME(), OrderHistoryData__sget_SHIPPED()))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_appendChild_1__hU(l_node, ModDomHelper__s_createNameValueNodes_3__hOSU(l_document, GLOBALS2__sget_VIEWNAME(), GLOBALS2__sget_VIEW()))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_node
        Exit
    Forever
    jt_5 = (jexc <> 0)
    If jt_5 Then
        jt_5 = (jr_catch(jcid_Exception))
    EndIf
    If jt_5 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_XSLLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(DateRangeOrderHistoryView__uget_logUtil(this), jgetf_FAILURE(DateRangeOrderHistoryView__uget_commonStrings(this)), this, jr_str(jls_9bed7bde36131d90), l_e)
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
Function DateRangeOrderHistoryView__m_isValid_0%(this%)
    Local l_isValid%, jt_0%, jt_1%, l_calendar%, l_currentTime%, l_rangeDate%, l_oneHour%, l_oneDay%
    Local l_oneWeek%, l_thirtyDays%, l_rangeDateLong%, l_time%, jt_2%, jt_3%, l_stringBuffer%
    Local jt_4%, l_e%
    Repeat
        l_isValid = 1
        jt_1 = (DateRangeOrderHistoryView__uget_dateType(this) = 0)
        If Not jt_1 Then
            jt_0 = (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_dateType(this), OrderHistoryData__sget_TYPELONG()) <> 0)
            If jt_0 Then
                jt_0 = (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_dateType(this), OrderHistoryData__sget_TYPECAESAR()) <> 0)
            EndIf
            jt_1 = (jt_0)
        EndIf
        If jt_1 Then
            l_isValid = 0
        EndIf
        If (DateRangeOrderHistoryView__uget_dateType(this) <> 0) Then
            If (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_dateType(this), OrderHistoryData__sget_TYPELONG()) = 0) Then
                l_calendar = Calendar__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_currentTime = jm_getTimeInMillis_0(l_calendar)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_rangeDate = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_command(this), DateRangeOrderHistoryView__uget_VIEWORDERSINLASTHOUR(this)) = 0) Then
                    l_oneHour = ((60 * 60) * 1000)
                    l_rangeDate = jm_toString_0(Long__new_1(l_oneHour))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_command(this), DateRangeOrderHistoryView__uget_VIEWORDERSINLASTDAY(this)) = 0) Then
                    l_oneDay = (((24 * 60) * 60) * 1000)
                    l_rangeDate = jm_toString_0(Long__new_1(l_oneDay))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_command(this), DateRangeOrderHistoryView__uget_VIEWORDERSINLASTWEEK(this)) = 0) Then
                    l_oneWeek = ((((7 * 24) * 60) * 60) * 1000)
                    l_rangeDate = jm_toString_0(Long__new_1(l_oneWeek))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_command(this), DateRangeOrderHistoryView__uget_VIEWORDERSINLAST30DAYS(this)) = 0) Then
                    l_thirtyDays = ((((30 * 24) * 60) * 60) * 1000)
                    l_rangeDate = jm_toString_0(Long__new_1(l_thirtyDays))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                ElseIf (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_command(this), DateRangeOrderHistoryView__uget_VIEWALLORDERS(this)) = 0) Then
                    l_rangeDate = jm_toString_0(Long__new_1(l_currentTime))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                l_rangeDateLong = jm_longValue_0(Long__new_1(l_rangeDate))
                If (jexc <> 0) Then
                    Exit
                EndIf
                DateRangeOrderHistoryView__uset_fromDate(this, jm_toString_0(Long__new_1((l_currentTime - l_rangeDateLong))))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_time = jr_newString1(jm_toString_0(Long__new_1(l_currentTime)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                DateRangeOrderHistoryView__uset_toDate(this, l_time)
            ElseIf (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_dateType(this), OrderHistoryData__sget_TYPECAESAR()) = 0) Then
                l_calendar = Calendar__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setCalendar_5__hOSSSS(TimeUtil__s_getInstance_0(), l_calendar, DateRangeOrderHistoryView__uget_fromYear(this), DateRangeOrderHistoryView__uget_fromMonth(this), DateRangeOrderHistoryView__uget_fromDay(this), DateRangeOrderHistoryView__uget_fromHour(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                DateRangeOrderHistoryView__uset_fromDate(this, jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_setCalendar_5__hOSSSS(TimeUtil__s_getInstance_0(), l_calendar, DateRangeOrderHistoryView__uget_toYear(this), DateRangeOrderHistoryView__uget_toMonth(this), DateRangeOrderHistoryView__uget_toDay(this), DateRangeOrderHistoryView__uget_toHour(this))
                If (jexc <> 0) Then
                    Exit
                EndIf
                DateRangeOrderHistoryView__uset_toDate(this, jm_toString_0(Long__new_1(jm_getTimeInMillis_0(l_calendar))))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jt_2 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), DateRangeOrderHistoryView__uget_toDate(this)) <> 0)
            If Not jt_2 Then
                jt_2 = (jm_length_0(DateRangeOrderHistoryView__uget_toDate(this)) > DateRangeOrderHistoryView__uget_MAXLEN(this))
            EndIf
            If jt_2 Then
                l_isValid = 0
            EndIf
            jt_3 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), DateRangeOrderHistoryView__uget_fromDate(this)) <> 0)
            If Not jt_3 Then
                jt_3 = (jm_length_0(DateRangeOrderHistoryView__uget_fromDate(this)) > DateRangeOrderHistoryView__uget_MAXLEN(this))
            EndIf
            If jt_3 Then
                l_isValid = 0
            EndIf
        EndIf
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_stringBuffer = StringMaker__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_376c36e99672acd9))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, DateRangeOrderHistoryView__uget_fromDate(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_fb4dc5e41f85b695))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, DateRangeOrderHistoryView__uget_toDate(this))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, jr_str(jls_9371d7a2e3ae86a0))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(DateRangeOrderHistoryView__uget_logUtil(this), jm_toString_0(l_stringBuffer), this, jgetf_IS_VALID(DateRangeOrderHistoryView__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_isValid
        Exit
    Forever
    jt_4 = (jexc <> 0)
    If jt_4 Then
        jt_4 = (jr_catch(jcid_Exception))
    EndIf
    If jt_4 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEW(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(DateRangeOrderHistoryView__uget_logUtil(this), jr_str(jls_2d61525bb9bf971e), this, jgetf_IS_VALID(DateRangeOrderHistoryView__uget_commonStrings(this)), l_e)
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
Function DateRangeOrderHistoryView__m_toValidationInfoDoc_0%(this%)
    Return 0
    Return 0
    Return 0
End Function
Function DateRangeOrderHistoryView__m_toValidationInfoNode_1__pO%(this%, p_document%)
    Local l_document%
    l_document = p_document
    Return 0
    Return 0
    Return 0
End Function
Function DateRangeOrderHistoryView__m_validationInfo_0%(this%)
    Local l_result%, jt_0%, jt_1%, jt_2%, jt_3%, jt_4%, l_e%
    Repeat
        l_result = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        jt_1 = (DateRangeOrderHistoryView__uget_dateType(this) = 0)
        If Not jt_1 Then
            jt_0 = (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_dateType(this), OrderHistoryData__sget_TYPELONG()) <> 0)
            If jt_0 Then
                jt_0 = (jm_compareTo_1__hS(DateRangeOrderHistoryView__uget_dateType(this), OrderHistoryData__sget_TYPECAESAR()) <> 0)
            EndIf
            jt_1 = (jt_0)
        EndIf
        If jt_1 Then
            jm_append_1__hS(l_result, jr_str(jls_ecd740a07c3a803a))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_2 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), DateRangeOrderHistoryView__uget_toDate(this)) <> 0)
        If Not jt_2 Then
            jt_2 = (jm_length_0(DateRangeOrderHistoryView__uget_toDate(this)) > DateRangeOrderHistoryView__uget_MAXLEN(this))
        EndIf
        If jt_2 Then
            jm_append_1__hS(l_result, jr_str(jls_13ec2bbce60a3cda))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_3 = (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), DateRangeOrderHistoryView__uget_fromDate(this)) <> 0)
        If Not jt_3 Then
            jt_3 = (jm_length_0(DateRangeOrderHistoryView__uget_fromDate(this)) > DateRangeOrderHistoryView__uget_MAXLEN(this))
        EndIf
        If jt_3 Then
            jm_append_1__hS(l_result, jr_str(jls_62b3289bacf7e304))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return jm_toString_0(l_result)
        Exit
    Forever
    jt_4 = (jexc <> 0)
    If jt_4 Then
        jt_4 = (jr_catch(jcid_Exception))
    EndIf
    If jt_4 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_VIEWERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(DateRangeOrderHistoryView__uget_logUtil(this), jr_str(jls_9ecf65e27f9ebd5e), this, jr_str(jls_214e90bdefb51a26), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        Return jr_str(jls_159b8b9cf207cd12)
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DateRangeOrderHistoryView__m_getTransformInfoInterface_0%(this%)
    Return HttpStoreComponentView__m_getTransformInfoInterface_0(this)
    Return 0
    Return 0
End Function
; jstr jls_10a4eaa11191fab0 "Last Week"
; jstr jls_13ec2bbce60a3cda "Invalid To Date"
; jstr jls_159b8b9cf207cd12 "Error Getting Validation Info"
; jstr jls_1ab115f0eca10e28 "Last Hour"
; jstr jls_1bda80f2be4d3658 "view"
; jstr jls_214e90bdefb51a26 "validationInfo()"
; jstr jls_21756e85c3b094cd "Adding Partially Shipped Orders"
; jstr jls_23e59c124015fec2 "Adding Preprocessing Orders"
; jstr jls_2d61525bb9bf971e "Exception in validation"
; jstr jls_376c36e99672acd9 "Attempt to View orders in (fromDate="
; jstr jls_5f29e31412127f56 ") and status"
; jstr jls_62b3289bacf7e304 "Invalid From Date"
; jstr jls_645b9a206da9e882 "Adding Processing Orders"
; jstr jls_7de315f2cb4f7c4f "Adding Shipped Orders"
; jstr jls_8b4a6d5f190c1441 "Last Day"
; jstr jls_8e4c2c036312a624 "Adding Cancelled Orders"
; jstr jls_9371d7a2e3ae86a0 ")"
; jstr jls_9bed7bde36131d90 "toXmlNode"
; jstr jls_9c680defe5574c83 "30 Days"
; jstr jls_9ecf65e27f9ebd5e "Failed to generate validation error info"
; jstr jls_a4e49ef66b076555 "toDomNode"
; jstr jls_d8d7ad6abfd08c27 "View All"
; jstr jls_e7d89f033c027be4 "view()"
; jstr jls_ecd740a07c3a803a "DATETYPE not recognized"
; jstr jls_ed2b5c0139cec8ad "on"
; jstr jls_fb4dc5e41f85b695 ",toDate="

