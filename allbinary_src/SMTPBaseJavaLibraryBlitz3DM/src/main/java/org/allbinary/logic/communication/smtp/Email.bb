; jpackage org.allbinary.logic.communication.smtp
; jclass Email extends Object implements EmailInterface
; jfield Email logUtil commonStrings msg properties bs isDebug
Global Email__sinit% = 0
Global Email__sv_DEBUG% = 0
Function Email__sget_DEBUG%()
    Email__clinit()
    Return Email__sv_DEBUG
    Return 0
End Function
Function Email__sset_DEBUG%(v%)
    Email__clinit()
    Email__sv_DEBUG = v
    Return v
    Return 0
End Function
Global Email__sv_SMTP_HOST% = 0
Function Email__sget_SMTP_HOST%()
    Email__clinit()
    Return Email__sv_SMTP_HOST
    Return 0
End Function
Function Email__sset_SMTP_HOST%(v%)
    Email__clinit()
    Email__sv_SMTP_HOST = v
    Return v
    Return 0
End Function
Global Email__sv_SMTP_PORT% = 0
Function Email__sget_SMTP_PORT%()
    Email__clinit()
    Return Email__sv_SMTP_PORT
    Return 0
End Function
Function Email__sset_SMTP_PORT%(v%)
    Email__clinit()
    Email__sv_SMTP_PORT = v
    Return v
    Return 0
End Function
Global Email__sv_SMTP_USER% = 0
Function Email__sget_SMTP_USER%()
    Email__clinit()
    Return Email__sv_SMTP_USER
    Return 0
End Function
Function Email__sset_SMTP_USER%(v%)
    Email__clinit()
    Email__sv_SMTP_USER = v
    Return v
    Return 0
End Function
Global Email__sv_SMTP_RETURN_ADDRESS% = 0
Function Email__sget_SMTP_RETURN_ADDRESS%()
    Email__clinit()
    Return Email__sv_SMTP_RETURN_ADDRESS
    Return 0
End Function
Function Email__sset_SMTP_RETURN_ADDRESS%(v%)
    Email__clinit()
    Email__sv_SMTP_RETURN_ADDRESS = v
    Return v
    Return 0
End Function
Global Email__sv_SMTP_LOCAL_HOST% = 0
Function Email__sget_SMTP_LOCAL_HOST%()
    Email__clinit()
    Return Email__sv_SMTP_LOCAL_HOST
    Return 0
End Function
Function Email__sset_SMTP_LOCAL_HOST%(v%)
    Email__clinit()
    Email__sv_SMTP_LOCAL_HOST = v
    Return v
    Return 0
End Function
Function Email__clinit%()
    If (Email__sinit <> 0) Then
        Return 0
    EndIf
    Email__sinit = 1
    Object__clinit()
    Email__sv_DEBUG = jr_str(jls_d2684226a9171332)
    Email__sv_SMTP_HOST = jr_str(jls_e90323a190eae151)
    Email__sv_SMTP_PORT = jr_str(jls_c244ff595d27d766)
    Email__sv_SMTP_USER = jr_str(jls_e4c75d82380fd175)
    Email__sv_SMTP_RETURN_ADDRESS = jr_str(jls_4dc1dcb950643446)
    Email__sv_SMTP_LOCAL_HOST = jr_str(jls_78345b36ac74d199)
    Return 0
    Return 0
End Function
Function Email__initFields%(this%)
    Email__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Email__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Email__init_7%(this%, p_from%, p_to%, p_subject%, p_server%, p_textBody%, p_htmlAttachment%, p_contentBase%)
    Local l_from%, l_to%, l_subject%, l_server%, l_textBody%, l_htmlAttachment%, l_contentBase%
    l_from = p_from
    l_to = p_to
    l_subject = p_subject
    l_server = p_server
    l_textBody = p_textBody
    l_htmlAttachment = p_htmlAttachment
    l_contentBase = p_contentBase
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Email__initFields(this)
    Email__uset_isDebug(this, 0)
    jm_init_7__hSSSSSSS(this, l_from, l_to, l_subject, l_server, l_textBody, l_htmlAttachment, l_contentBase)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Email__new_7%(p_from%, p_to%, p_subject%, p_server%, p_textBody%, p_htmlAttachment%, p_contentBase%)
    Local this%
    Email__clinit()
    this = jnew(jcid_Email, jsize_Email)
    Email__init_7(this, p_from, p_to, p_subject, p_server, p_textBody, p_htmlAttachment, p_contentBase)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Email__init_8%(this%, p_from%, p_to%, p_subject%, p_server%, p_textBody%, p_htmlAttachment%, p_contentBase%, p_isDebug%)
    Local l_from%, l_to%, l_subject%, l_server%, l_textBody%, l_htmlAttachment%, l_contentBase%
    Local l_isDebug%
    l_from = p_from
    l_to = p_to
    l_subject = p_subject
    l_server = p_server
    l_textBody = p_textBody
    l_htmlAttachment = p_htmlAttachment
    l_contentBase = p_contentBase
    l_isDebug = p_isDebug
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Email__initFields(this)
    Email__uset_isDebug(this, l_isDebug)
    jm_init_7__hSSSSSSS(this, l_from, l_to, l_subject, l_server, l_textBody, l_htmlAttachment, l_contentBase)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Email__new_8%(p_from%, p_to%, p_subject%, p_server%, p_textBody%, p_htmlAttachment%, p_contentBase%, p_isDebug%)
    Local this%
    Email__clinit()
    this = jnew(jcid_Email, jsize_Email)
    Email__init_8(this, p_from, p_to, p_subject, p_server, p_textBody, p_htmlAttachment, p_contentBase, p_isDebug)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Email__m_init_7__pSSSSSSS%(this%, p_from%, p_to%, p_subject%, p_server%, p_textBody%, p_htmlAttachment%, p_contentBase%)
    Local l_from%, l_to%, l_subject%, l_server%, l_textBody%, l_htmlAttachment%, l_contentBase%
    Local l_stringValidationUtil%, jt_0%, l_mimeBodyParts%, l_internetHeaders%, jt_1%, jt_2%
    Local jt_3%, jt_4%, jt_5%, jt_6%, l_e%, l_commonStrings%
    l_from = p_from
    l_to = p_to
    l_subject = p_subject
    l_server = p_server
    l_textBody = p_textBody
    l_htmlAttachment = p_htmlAttachment
    l_contentBase = p_contentBase
    Repeat
        l_stringValidationUtil = StringValidationUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEmpty_1__hS(l_stringValidationUtil, l_htmlAttachment) = 0) Then
            jt_0 = 2
        Else
            jt_0 = 1
        EndIf
        l_mimeBodyParts = jr_newArray(jt_0)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_aset(l_mimeBodyParts, 0, MimeBodyPart__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setText_1__hS(jr_aget(l_mimeBodyParts, 0), l_textBody)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEmpty_1__hS(l_stringValidationUtil, l_htmlAttachment) = 0) Then
            l_internetHeaders = InternetHeaders__new_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_addHeader_2__hSS(l_internetHeaders, jr_str(jls_dc105ac52c237f9f), jr_str(jls_6ffaad09c30216c3))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_isEmpty_1__hS(l_stringValidationUtil, l_contentBase) = 0) Then
                jm_addHeader_2__hSS(l_internetHeaders, jr_str(jls_1ef3e2749b41f322), l_contentBase)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jr_aset(l_mimeBodyParts, 1, MimeBodyPart__new_2(l_internetHeaders, jm_getBytes_0(l_htmlAttachment)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jt_3 = this
        jt_4 = l_server
        jt_1 = jr_newArray(1)
        jr_aput(jt_1, 0, InternetAddress__new_1(l_from))
        jt_5 = jt_1
        jt_2 = jr_newArray(1)
        jr_aput(jt_2, 0, InternetAddress__new_1(l_to))
        jm_init_8__hSOAAAASA(jt_3, jt_4, 0, jt_5, jt_2, 0, 0, l_subject, l_mimeBodyParts)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_6 = (jexc <> 0)
    If jt_6 Then
        jt_6 = (jr_catch(jcid_Exception))
    EndIf
    If jt_6 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            l_commonStrings = CommonStrings__s_getInstance_0()
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_put_4__hSOSU(Email__uget_logUtil(this), jgetf_EXCEPTION(l_commonStrings), this, jr_str(jls_51ca18580148f7f7), l_e)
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
Function Email__m_init_8__pSOAAAASA%(this%, p_server%, p_authenticator%, p_addresses_from%, p_addresses_to%, p_addresses_cc%, p_addresses_bcc%, p_subject%, p_mimeBodyParts%)
    Local l_server%, l_authenticator%, l_addresses_from%, l_addresses_to%, l_addresses_cc%, l_addresses_bcc%
    Local l_subject%, l_mimeBodyParts%, l_hostName%, jt_0%, l_e%, l_session%, l_printStream%
    Local l_mimeMultipart%, l_i%, jfirst_N76035%
    l_server = p_server
    l_authenticator = p_authenticator
    l_addresses_from = p_addresses_from
    l_addresses_to = p_addresses_to
    l_addresses_cc = p_addresses_cc
    l_addresses_bcc = p_addresses_bcc
    l_subject = p_subject
    l_mimeBodyParts = p_mimeBodyParts
    Email__uset_properties(this, Properties__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_put_2__hSS(Email__uget_properties(this), Email__sget_SMTP_HOST(), l_server)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_hostName = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isEmpty_1__hS(StringValidationUtil__s_getInstance_0(), l_hostName) <> 0) Then
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_EMAILLOGGINGERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(Email__uget_logUtil(this), jr_str(jls_90398c92ae0221c6), this, jr_str(jls_e67906ab4373125a))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            jm_put_2__hSS(Email__uget_properties(this), Email__sget_SMTP_LOCAL_HOST(), jr_str(jls_0917a7eec54eb077))
            If (jexc <> 0) Then
                Exit
            EndIf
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
            jm_put_4__hSOSU(Email__uget_logUtil(this), jr_str(jls_9b8c846e72e13bd5), this, jr_str(jls_e67906ab4373125a), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
        jm_put_2__hSS(Email__uget_properties(this), Email__sget_SMTP_LOCAL_HOST(), jr_str(jls_0917a7eec54eb077))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (Email__uget_isDebug(this) <> 0) Then
        jm_put_2__hSS(Email__uget_properties(this), Email__sget_DEBUG(), jr_str(jls_b326b5062b2f0e69))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    l_session = Session__s_getInstance_2__hOO(Email__uget_properties(this), l_authenticator)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (Email__uget_isDebug(this) <> 0) Then
        jm_setDebug_1__hZ(l_session, 1)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Email__uset_bs(this, ByteArrayOutputStream__new_0())
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_printStream = PrintStream__new_1(Email__uget_bs(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_setDebugOut_1__hO(l_session, l_printStream)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Email__uset_msg(this, MimeMessage__new_1(l_session))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_addFrom_1__hA(Email__uget_msg(this), l_addresses_from)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRecipients_2__hSA(Email__uget_msg(this), jgetf_TO(Message__sget_RecipientType()), l_addresses_to)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRecipients_2__hSA(Email__uget_msg(this), jgetf_CC(Message__sget_RecipientType()), l_addresses_cc)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setRecipients_2__hSA(Email__uget_msg(this), jgetf_BCC(Message__sget_RecipientType()), l_addresses_bcc)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setSubject_1__hS(Email__uget_msg(this), l_subject)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_mimeMultipart = MimeMultipart__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N76035 = 1
    Repeat
        If (Not jfirst_N76035) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N76035 = 0
        If (Not (l_i < jr_alen(l_mimeBodyParts))) Then
            Exit
        EndIf
        jm_addBodyPart_1__hO(l_mimeMultipart, jr_aget(l_mimeBodyParts, l_i))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_setContent_1__hO(Email__uget_msg(this), l_mimeMultipart)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Email__m_getMimeMessage_0%(this%)
    Return Email__uget_msg(this)
    Return 0
    Return 0
End Function
Function Email__m_getDebugInfo_0%(this%)
    If (Email__uget_isDebug(this) <> 0) Then
        Return jr_concat(jr_str(jls_c04eb85f18db222c), jr_strOf(jr_newString1(jm_toString_0(Email__uget_bs(this)))))
    Else
        Return jr_str(jls_81f0e2135444be15)
    EndIf
    Return 0
    Return 0
End Function
Function Email__m_log_0%(this%)
    Return jr_concat(jr_str(jls_65053fe70010863c), jm_toString_0(jm_toHashMap_0(this)))
    Return 0
    Return 0
End Function
Function Email__m_toHashMap_0%(this%)
    Local l_hashMap%, l_addresses%, l_index%, jfirst_N76853%, jfirst_N77092%, jfirst_N77331%
    Local jfirst_N77570%, l_mimeMultipart%, jfirst_N77859%, l_content%, jt_0%, l_e%
    Repeat
        l_hashMap = jm_createHashMap_0(StdUtil__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_put_2__hSO(l_hashMap, EmailData__sget_SERVER(), jm_get_1__hS(Email__uget_properties(this), Email__sget_SMTP_HOST()))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_addresses = jm_getFrom_0(Email__uget_msg(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_addresses <> 0) Then
            l_index = 0
            jfirst_N76853 = 1
            Repeat
                If (Not jfirst_N76853) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N76853 = 0
                If (Not (l_index < jr_alen(l_addresses))) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_hashMap, EmailData__sget_FROM(), jm_toString_0(jr_aget(l_addresses, l_index)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_addresses = jm_getRecipients_1__hS(Email__uget_msg(this), jgetf_TO(Message__sget_RecipientType()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_addresses <> 0) Then
            l_index = 0
            jfirst_N77092 = 1
            Repeat
                If (Not jfirst_N77092) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N77092 = 0
                If (Not (l_index < jr_alen(l_addresses))) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_hashMap, EmailData__sget_TO(), jm_toString_0(jr_aget(l_addresses, l_index)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_addresses = jm_getRecipients_1__hS(Email__uget_msg(this), jgetf_CC(Message__sget_RecipientType()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_addresses <> 0) Then
            l_index = 0
            jfirst_N77331 = 1
            Repeat
                If (Not jfirst_N77331) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N77331 = 0
                If (Not (l_index < jr_alen(l_addresses))) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_hashMap, EmailData__sget_CC(), jm_toString_0(jr_aget(l_addresses, l_index)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_addresses = jm_getRecipients_1__hS(Email__uget_msg(this), jgetf_BCC(Message__sget_RecipientType()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_addresses <> 0) Then
            l_index = 0
            jfirst_N77570 = 1
            Repeat
                If (Not jfirst_N77570) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N77570 = 0
                If (Not (l_index < jr_alen(l_addresses))) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_hashMap, EmailData__sget_BCC(), jm_toString_0(jr_aget(l_addresses, l_index)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_put_2__hSU(l_hashMap, EmailData__sget_SUBJECT(), jm_getSubject_0(Email__uget_msg(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_mimeMultipart = jm_getContent_0(Email__uget_msg(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_mimeMultipart <> 0) Then
            l_index = 0
            jfirst_N77859 = 1
            Repeat
                If (Not jfirst_N77859) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N77859 = 0
                If (Not (l_index < jm_getCount_0(l_mimeMultipart))) Then
                    Exit
                EndIf
                l_content = jm_getContent_0(jm_getBodyPart_1__hI(l_mimeMultipart, l_index))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_2__hSS(l_hashMap, EmailData__sget_CONTENT(), l_content)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Return l_hashMap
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
            jm_put_4__hSOSU(Email__uget_logUtil(this), jgetf_EXCEPTION(Email__uget_commonStrings(this)), this, jr_str(jls_dbbcf098f17cc70c), l_e)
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
Function Email__m_toXmlNode_1__pO%(this%, p_document%)
    Local l_document%, l_node%
    l_document = p_document
    l_node = ModDomHelper__s_createNameValueNodes_3__hOSO(l_document, EmailData__sget_NAME(), jm_toHashMap_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_node
    Return 0
    Return 0
End Function
Function Email__m_toXmlDoc_0%(this%)
    jthrow(Exception__new_1(jgetf_NOT_IMPLEMENTED(CommonStrings__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0917a7eec54eb077 "FakeHostName"
; jstr jls_1ef3e2749b41f322 "Content-Base"
; jstr jls_4dc1dcb950643446 "mail.from"
; jstr jls_51ca18580148f7f7 "emailConstructor"
; jstr jls_65053fe70010863c "~000AHashMap: "
; jstr jls_6ffaad09c30216c3 "text/html"
; jstr jls_78345b36ac74d199 "mail.smtp.localhost"
; jstr jls_81f0e2135444be15 "Debugging Is Off"
; jstr jls_90398c92ae0221c6 "Unable to get HostName so using fake"
; jstr jls_9b8c846e72e13bd5 "Continuing on Exception: Unable to get HostName"
; jstr jls_b326b5062b2f0e69 "true"
; jstr jls_c04eb85f18db222c "More Logging Before This To Standard Out: "
; jstr jls_c244ff595d27d766 "mail.smtp.port"
; jstr jls_d2684226a9171332 "mail.debug"
; jstr jls_dbbcf098f17cc70c "toHashMap()"
; jstr jls_dc105ac52c237f9f "Content-Type"
; jstr jls_e4c75d82380fd175 "mail.smtp.user"
; jstr jls_e67906ab4373125a "init()"
; jstr jls_e90323a190eae151 "mail.smtp.host"

