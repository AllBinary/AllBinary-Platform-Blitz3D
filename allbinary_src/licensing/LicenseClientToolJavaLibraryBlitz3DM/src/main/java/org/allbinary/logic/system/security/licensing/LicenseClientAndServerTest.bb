; jpackage org.allbinary.logic.system.security.licensing
; jclass LicenseClientAndServerTest extends Object
; jfield LicenseClientAndServerTest logUtil vector
Global LicenseClientAndServerTest__sinit% = 0
Function LicenseClientAndServerTest__clinit%()
    If (LicenseClientAndServerTest__sinit <> 0) Then
        Return 0
    EndIf
    LicenseClientAndServerTest__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function LicenseClientAndServerTest__initFields%(this%)
    LicenseClientAndServerTest__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseClientAndServerTest__uset_vector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LicenseClientAndServerTest__init_1%(this%, p_options%)
    Local l_options%, l_index%, jfirst_N69582%, l_file%, l_reader%, l_lineNumberReader%
    l_options = p_options
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    LicenseClientAndServerTest__initFields(this)
    jm_setFilePath_1__hS(LicenseInitInfoUtil__s_getInstance_0(), jr_concat(PrintLicenseInitInfo__sget_PATH(), jgetf_INIT_PATH(PATH_GLOBALS__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 1
    jfirst_N69582 = 1
    Repeat
        If (Not jfirst_N69582) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69582 = 0
        If (Not (l_index < jr_alen(l_options))) Then
            Exit
        EndIf
        jm_add_1__hS(LicenseClientAndServerTest__uget_vector(this), jr_aget(l_options, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jr_alen(l_options) < 2) Then
        l_file = File__new_1(jr_concat(PrintLicenseInitInfo__sget_PATH(), jr_str(jls_291e3015f5fe531f)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_reader = FileReader__new_1(l_file)
        If (jexc <> 0) Then
            Return 0
        EndIf
        l_lineNumberReader = LineNumberReader__new_1(l_reader)
        If (jexc <> 0) Then
            Return 0
        EndIf
        While (jm_ready_0(l_lineNumberReader) <> 0)
            jm_add_1__hU(LicenseClientAndServerTest__uget_vector(this), jm_readLine_0(l_lineNumberReader))
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function LicenseClientAndServerTest__new_1%(p_options%)
    Local this%
    LicenseClientAndServerTest__clinit()
    this = jnew(jcid_LicenseClientAndServerTest, jsize_LicenseClientAndServerTest)
    LicenseClientAndServerTest__init_1(this, p_options)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LicenseClientAndServerTest__m_test_0%(this%)
    Local l_stringBuffer%, l_list%, l_TESTING%, l_PROCESSING%, l_END%, l_RESULT%, l_size%, l_index%
    Local jfirst_N70331%, l_serverName%, l_licenseInitInfo%, l_abeClientInformation%, l_xmlRpcAbeLicenseClient%
    Local l_abeLicenseInterface%, jt_0%, l_e%, jt_1%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Repeat
        l_list = BasicArrayListD__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_TESTING = jr_str(jls_3f7c00828b569089)
        l_PROCESSING = jr_str(jls_ef3e762ab55aac9b)
        l_END = jr_str(jls_aa75d7800eae55a5)
        l_RESULT = jr_str(jls_a3b9f028b2e67fe6)
        l_size = jm_size_0(LicenseClientAndServerTest__uget_vector(this))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N70331 = 1
        Repeat
            If (Not jfirst_N70331) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N70331 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jm_append_1__hS(l_stringBuffer, l_TESTING)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_serverName = jm_get_1__hI(LicenseClientAndServerTest__uget_vector(this), l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            Repeat
                l_licenseInitInfo = LicenseInitInfo__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_addServer_1__hS(l_licenseInitInfo, l_serverName)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_write_1__hO(LicenseInitInfoUtil__s_getInstance_0(), l_licenseInitInfo)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_abeClientInformation = AbeClientInformationInterfaceFactory__s_getInstance_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_xmlRpcAbeLicenseClient = XmlRpcAbeLicenseRetrievalClient__new_1(l_abeClientInformation)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_abeLicenseInterface = jm_get_1__hN(l_xmlRpcAbeLicenseClient, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_abeLicenseInterface <> 0) Then
                    jm_append_1__hS(l_stringBuffer, l_PROCESSING)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_append_1__hS(l_stringBuffer, jm_toString_0(l_abeLicenseInterface))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
                jm_append_1__hS(l_stringBuffer, l_END)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(LicenseClientAndServerTest__uget_logUtil(this), jr_concat(l_RESULT, jm_toString_0(l_stringBuffer)), this, jr_str(jls_098f6bcd4621d373))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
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
                jm_add_1__hS(l_list, l_serverName)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_put_4__hSOSU(LicenseClientAndServerTest__uget_logUtil(this), jr_concat(jr_str(jls_e9ac814a23d6e2c9), jm_toString_0(l_stringBuffer)), this, jr_str(jls_098f6bcd4621d373), l_e)
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_putF_3__hSOS(LicenseClientAndServerTest__uget_logUtil(this), jr_concat(jr_concat(jr_concat(jr_str(jls_3c3e960a65df5c2c), jr_strOfLong(jm_size_0(l_list))), jr_str(jls_d7ac059b25f0c4fa)), jm_toString_0(l_list)), this, jr_str(jls_098f6bcd4621d373))
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_Exception))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(LicenseClientAndServerTest__uget_logUtil(this), jr_concat(jr_str(jls_e9ac814a23d6e2c9), jm_toString_0(l_stringBuffer)), this, jr_str(jls_098f6bcd4621d373), l_e)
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
Function LicenseClientAndServerTest__s_main_1__pA%(p_args%)
    Local l_args%, l_licensingTest%, jt_0%, l_e%, l_logUtil%
    LicenseClientAndServerTest__clinit()
    l_args = p_args
    Repeat
        l_licensingTest = LicenseClientAndServerTest__new_1(l_args)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_test_0(l_licensingTest)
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
        l_logUtil = LogUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_4__hSSSU(l_logUtil, jgetf_EXCEPTION(CommonStrings__s_getInstance_0()), jr_str(jls_ea83b916b3f52eec), jr_str(jls_ea83b916b3f52eec), l_e)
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
; jstr jls_098f6bcd4621d373 "test"
; jstr jls_291e3015f5fe531f "testlicenseservers.txt"
; jstr jls_3c3e960a65df5c2c "Total Servers Failed: "
; jstr jls_3f7c00828b569089 "Testing with new licence:<br/>"
; jstr jls_a3b9f028b2e67fe6 "Test Result: "
; jstr jls_aa75d7800eae55a5 "<br/>End<br/>"
; jstr jls_d7ac059b25f0c4fa " Failed Servers: "
; jstr jls_e9ac814a23d6e2c9 "Test Error: "
; jstr jls_ea83b916b3f52eec "main()"
; jstr jls_ef3e762ab55aac9b "Processing: <br/>"

