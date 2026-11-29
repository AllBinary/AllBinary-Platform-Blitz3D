; jpackage org.allbinary.logic.system.security.licensing
; jclass PrintLicenseInitInfo extends Object
Global PrintLicenseInitInfo__sinit% = 0
Global PrintLicenseInitInfo__sv_PATH% = 0
Function PrintLicenseInitInfo__sget_PATH%()
    PrintLicenseInitInfo__clinit()
    Return PrintLicenseInitInfo__sv_PATH
    Return 0
End Function
Function PrintLicenseInitInfo__sset_PATH%(v%)
    PrintLicenseInitInfo__clinit()
    PrintLicenseInitInfo__sv_PATH = v
    Return v
    Return 0
End Function
Function PrintLicenseInitInfo__clinit%()
    If (PrintLicenseInitInfo__sinit <> 0) Then
        Return 0
    EndIf
    PrintLicenseInitInfo__sinit = 1
    Object__clinit()
    PrintLicenseInitInfo__sv_PATH = jr_str(jls_e606319630d8e53b)
    Return 0
    Return 0
End Function
Function PrintLicenseInitInfo__initFields%(this%)
    Return 0
    Return 0
End Function
Function PrintLicenseInitInfo__init_1%(this%, p_options%)
    Local l_options%
    l_options = p_options
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PrintLicenseInitInfo__initFields(this)
    jm_setFilePath_1__hS(LicenseInitInfoUtil__s_getInstance_0(), jr_concat(PrintLicenseInitInfo__sget_PATH(), jgetf_INIT_PATH(PATH_GLOBALS__s_getInstance_0())))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function PrintLicenseInitInfo__new_1%(p_options%)
    Local this%
    PrintLicenseInitInfo__clinit()
    this = jnew(jcid_PrintLicenseInitInfo, jsize_PrintLicenseInitInfo)
    PrintLicenseInitInfo__init_1(this, p_options)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function PrintLicenseInitInfo__m_getLicenseInitInfo_0%(this%)
    Local l_licenseInitInfoUtil%
    l_licenseInitInfoUtil = LicenseInitInfoUtil__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jm_isFile_1__hS(FileFactory__s_getInstance_0(), jm_getFilePath_0(l_licenseInitInfoUtil)) <> 0) Then
        Return jm_read_0(l_licenseInitInfoUtil)
    Else
        jr_println(jr_concat(jr_str(jls_d72e2179429590c8), jm_getFilePath_0(l_licenseInitInfoUtil)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return LicenseInitInfo__new_0()
    EndIf
    Return 0
    Return 0
End Function
Function PrintLicenseInitInfo__m_printInitInfo_0%(this%)
    Local l_licenseInitInfo%, l_list%, l_size%, l_index%, jfirst_N68497%, jt_0%, l_e%
    Repeat
        l_licenseInitInfo = jm_getLicenseInitInfo_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        jr_println(jr_concat(jr_str(jls_0aaadb412d8efcfb), jm_getLicenseId_0(l_licenseInitInfo)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = jm_getServerList_0(l_licenseInitInfo)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jm_size_0(l_list)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index = 0
        jfirst_N68497 = 1
        Repeat
            If (Not jfirst_N68497) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N68497 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jr_println(jr_concat(jr_str(jls_b641cae53355e30d), jr_strOf(jm_get_1__hI(l_list, l_index))))
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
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
Function PrintLicenseInitInfo__s_main_1__pA%(p_args%)
    Local l_args%, l_initInfo%
    PrintLicenseInitInfo__clinit()
    l_args = p_args
    l_initInfo = PrintLicenseInitInfo__new_1(l_args)
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_printInitInfo_0(l_initInfo)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0aaadb412d8efcfb "License ID: "
; jstr jls_b641cae53355e30d "Lic Serv: "
; jstr jls_d72e2179429590c8 "No Licence File at: "
; jstr jls_e606319630d8e53b "G:\mnt\bc\mydev\work\allbinary_src\licensing\data\"
; jstr jls_f97d2eb0a6698789 "Error: "

