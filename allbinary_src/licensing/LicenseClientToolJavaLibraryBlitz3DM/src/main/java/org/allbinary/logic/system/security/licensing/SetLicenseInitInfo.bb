; jpackage org.allbinary.logic.system.security.licensing
; jclass SetLicenseInitInfo extends Object
; jfield SetLicenseInitInfo vector
Global SetLicenseInitInfo__sinit% = 0
Global SetLicenseInitInfo__sv_stdinput% = 0
Function SetLicenseInitInfo__sget_stdinput%()
    SetLicenseInitInfo__clinit()
    Return SetLicenseInitInfo__sv_stdinput
    Return 0
End Function
Function SetLicenseInitInfo__sset_stdinput%(v%)
    SetLicenseInitInfo__clinit()
    SetLicenseInitInfo__sv_stdinput = v
    Return v
    Return 0
End Function
Function SetLicenseInitInfo__clinit%()
    If (SetLicenseInitInfo__sinit <> 0) Then
        Return 0
    EndIf
    SetLicenseInitInfo__sinit = 1
    Object__clinit()
    SetLicenseInitInfo__sv_stdinput = BufferedReader__new_1(InputStreamReader__new_1(System__sget_in()))
    Return 0
    Return 0
End Function
Function SetLicenseInitInfo__initFields%(this%)
    SetLicenseInitInfo__uset_vector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SetLicenseInitInfo__init_1%(this%, p_options%)
    Local l_options%, l_index%, jfirst_N68804%
    l_options = p_options
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    SetLicenseInitInfo__initFields(this)
    jm_setFilePath_1__hS(LicenseInitInfoUtil__s_getInstance_0(), jr_concat(PrintLicenseInitInfo__sget_PATH(), jgetf_INIT_PATH(PATH_GLOBALS__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 1
    jfirst_N68804 = 1
    Repeat
        If (Not jfirst_N68804) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68804 = 0
        If (Not (l_index < jr_alen(l_options))) Then
            Exit
        EndIf
        jm_add_1__hS(SetLicenseInitInfo__uget_vector(this), jr_aget(l_options, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function SetLicenseInitInfo__new_1%(p_options%)
    Local this%
    SetLicenseInitInfo__clinit()
    this = jnew(jcid_SetLicenseInitInfo, jsize_SetLicenseInitInfo)
    SetLicenseInitInfo__init_1(this, p_options)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function SetLicenseInitInfo__m_getLicenseInitInfo_0%(this%)
    Local l_licenseInitInfoUtil%
    l_licenseInitInfoUtil = LicenseInitInfoUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFile_1__hS(FileFactory__s_getInstance_0(), jgetf_INITFILENAME(l_licenseInitInfoUtil)) <> 0) Then
        Return jm_read_0(l_licenseInitInfoUtil)
    Else
        Return LicenseInitInfo__new_0()
    EndIf
    Return 0
    Return 0
End Function
Function SetLicenseInitInfo__m_createNewLicenseInitInfo_1__pO%(this%, p_licenceServerVector%)
    Local l_licenceServerVector%, l_licenseInitInfo%, l_file%, l_reader%, l_lineNumberReader%
    Local jt_0%, l_e%
    l_licenceServerVector = p_licenceServerVector
    Repeat
        If (l_licenceServerVector = 0) Then
            jthrow(Exception__new_1(jr_str(jls_f75f14cb37c3b540)))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_licenseInitInfo = jm_getLicenseInitInfo_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_println(jr_str(jls_4898b7ee84407e16))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_clearServers_0(l_licenseInitInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_file = File__new_1(jr_concat(PrintLicenseInitInfo__sget_PATH(), jr_str(jls_634d84095f7338a1)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_reader = FileReader__new_1(l_file)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_lineNumberReader = LineNumberReader__new_1(l_reader)
        If (jexc <> 0) Then
            Exit
        EndIf
        While (jm_ready_0(l_lineNumberReader) <> 0)
            jm_addServer_1__hU(l_licenseInitInfo, jm_readLine_0(l_lineNumberReader))
            If (jexc <> 0) Then
                Exit
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_write_1__hO(LicenseInitInfoUtil__s_getInstance_0(), l_licenseInitInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_read_0(LicenseInitInfoUtil__s_getInstance_0())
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
        jr_print(jr_concat(jr_str(jls_f97d2eb0a6698789), jr_strOf(l_e)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_printStackTrace_0(l_e)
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
Function SetLicenseInitInfo__s_main_1__pA%(p_args%)
    Local l_args%, l_initInfo%
    SetLicenseInitInfo__clinit()
    l_args = p_args
    l_initInfo = SetLicenseInitInfo__new_1(l_args)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_createNewLicenseInitInfo_1__hO(l_initInfo, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_4898b7ee84407e16 "License Serv Example: http://www.dartstatistics.com/LicServ/serverssl.php"
; jstr jls_634d84095f7338a1 "licenseservers.txt"
; jstr jls_f75f14cb37c3b540 "null BasicArrayList Passed - Just Make Empty if you want"
; jstr jls_f97d2eb0a6698789 "Error: "

