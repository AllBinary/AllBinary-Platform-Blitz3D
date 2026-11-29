; jpackage org.allbinary.logic.system.os.env
; jclass RuntimeEnvironmentVariables extends Object
; jfield RuntimeEnvironmentVariables logUtil commonStrings
Global RuntimeEnvironmentVariables__sinit% = 0
Function RuntimeEnvironmentVariables__clinit%()
    If (RuntimeEnvironmentVariables__sinit <> 0) Then
        Return 0
    EndIf
    RuntimeEnvironmentVariables__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function RuntimeEnvironmentVariables__initFields%(this%)
    RuntimeEnvironmentVariables__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RuntimeEnvironmentVariables__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RuntimeEnvironmentVariables__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RuntimeEnvironmentVariables__initFields(this)
    Return 0
    Return 0
End Function
Function RuntimeEnvironmentVariables__new_0%()
    Local this%
    RuntimeEnvironmentVariables__clinit()
    this = jnew(jcid_RuntimeEnvironmentVariables, jsize_RuntimeEnvironmentVariables)
    RuntimeEnvironmentVariables__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RuntimeEnvironmentVariables__m_getTest1_0%(this%)
    Return System__s_getProperty_1__hS(jr_str(jls_e01e80b77d854d9c))
    Return 0
    Return 0
End Function
Function RuntimeEnvironmentVariables__m_getVariable_1__pS%(this%, p_var%)
    Local l_var%, l_environmentVariables%
    l_var = p_var
    l_environmentVariables = jm_get_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_getProperty_1__hS(l_environmentVariables, l_var)
    Return 0
    Return 0
End Function
Function RuntimeEnvironmentVariables__m_get_0%(this%)
    Local l_process%, l_environmentVariables%, l_operatingSystemInterface%, l_osName%, l_linuxCommand%
    Local l_windowsCommand%, l_solarisCommand%, l_operatingSystems%, l_processInputStreamReader%
    Local l_bufferedReader%, l_keyValuePair%, l_index%, l_key%, l_value%, jt_0%, l_e%
    Repeat
        l_process = 0
        l_environmentVariables = Properties__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_operatingSystemInterface = jm_getOperatingSystemInstance_0(OperatingSystemFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_osName = jm_getName_0(l_operatingSystemInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_linuxCommand = jr_str(jls_ff035a1dd7655da1)
        l_windowsCommand = jr_str(jls_b29bd0ac97ab5dd4)
        l_solarisCommand = l_linuxCommand
        l_operatingSystems = OperatingSystems__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(l_osName, jgetf_LINUX(l_operatingSystems)) = 0) Then
            l_process = jm_exec_1__hS(Runtime__s_getRuntime_0(), l_linuxCommand)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_indexOf_1__hS(l_osName, jgetf_WINDOWS(l_operatingSystems)) >= 0) Then
            l_process = jm_exec_1__hS(Runtime__s_getRuntime_0(), l_windowsCommand)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hS(l_osName, jgetf_SOLARIS(l_operatingSystems)) = 0) Then
            l_process = jm_exec_1__hS(Runtime__s_getRuntime_0(), l_solarisCommand)
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jthrow(Exception__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_processInputStreamReader = InputStreamReader__new_1(jm_getInputStream_0(l_process))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_bufferedReader = BufferedReader__new_1(l_processInputStreamReader)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_keyValuePair = 0
        Repeat
            l_keyValuePair = jm_readLine_0(l_bufferedReader)
            If Not ((l_keyValuePair) <> 0) Then Exit
            l_index = String__m_indexOfChar_1(l_keyValuePair, 61)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_key = jm_substring_2__hII(l_keyValuePair, 0, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_value = jm_substring_1__hI(l_keyValuePair, (l_index + 1))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_put_2__hSS(l_environmentVariables, l_key, l_value)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        Return l_environmentVariables
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(RuntimeEnvironmentVariables__uget_logUtil(this), jgetf_EXCEPTION(RuntimeEnvironmentVariables__uget_commonStrings(this)), this, jr_str(jls_712109514c51d857), l_e)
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
Function RuntimeEnvironmentVariables__m_getTempDir_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return System__s_getProperty_1__hS(jr_str(jls_72fe8961e9cad6df))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(RuntimeEnvironmentVariables__uget_logUtil(this), jgetf_EXCEPTION(RuntimeEnvironmentVariables__uget_commonStrings(this)), this, jr_str(jls_007fbc850202e475), l_e)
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
Function RuntimeEnvironmentVariables__m_getLibraryPath_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return System__s_getProperty_1__hS(jr_str(jls_23d614263166ca48))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(RuntimeEnvironmentVariables__uget_logUtil(this), jgetf_EXCEPTION(RuntimeEnvironmentVariables__uget_commonStrings(this)), this, jr_str(jls_dc1969cf39876422), l_e)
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
Function RuntimeEnvironmentVariables__m_getClassPath_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return System__s_getProperty_1__hS(jr_str(jls_64cf13a666c09982))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(RuntimeEnvironmentVariables__uget_logUtil(this), jgetf_EXCEPTION(RuntimeEnvironmentVariables__uget_commonStrings(this)), this, jr_str(jls_c550c84804a3e785), l_e)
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
Function RuntimeEnvironmentVariables__m_updateLibraryPath_1__pS%(this%, p_libPath%)
    Local l_libPath%, l_existingPath%, jt_0%, l_e%
    l_libPath = p_libPath
    Repeat
        l_existingPath = jm_getLibraryPath_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        System__s_setProperty_2__hSS(jr_str(jls_23d614263166ca48), jr_concat(jr_concat(l_libPath, jr_str(jls_853ae90f0351324b)), l_existingPath))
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(RuntimeEnvironmentVariables__uget_logUtil(this), jgetf_EXCEPTION(RuntimeEnvironmentVariables__uget_commonStrings(this)), this, jr_str(jls_656bd07d1160596b), l_e)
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
Function RuntimeEnvironmentVariables__m_getUserHome_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return System__s_getProperty_1__hS(jr_str(jls_0b46720a14b051e3))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(RuntimeEnvironmentVariables__uget_logUtil(this), jgetf_EXCEPTION(RuntimeEnvironmentVariables__uget_commonStrings(this)), this, jr_str(jls_fff9ca7b297b7abc), l_e)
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
Function RuntimeEnvironmentVariables__m_getUserDir_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Return System__s_getProperty_1__hS(jr_str(jls_7048547f254b8054))
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(RuntimeEnvironmentVariables__uget_logUtil(this), jgetf_EXCEPTION(RuntimeEnvironmentVariables__uget_commonStrings(this)), this, jr_str(jls_9a75a3bf1f38569e), l_e)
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
Function RuntimeEnvironmentVariables__m_set_0%(this%)
    Local jt_0%, l_e%
    Repeat
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(RuntimeEnvironmentVariables__uget_logUtil(this), jgetf_EXCEPTION(RuntimeEnvironmentVariables__uget_commonStrings(this)), this, jr_str(jls_712109514c51d857), l_e)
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
Function RuntimeEnvironmentVariables__m_setVariable_2__pSS%(this%, p_var%, p_val%)
    Local l_var%, l_val%, l_process%, l_operatingSystemInterface%, l_operatingSystems%, l_osName%
    Local l_windowsCommand%, jt_0%, l_e%
    l_var = p_var
    l_val = p_val
    Repeat
        l_process = 0
        l_operatingSystemInterface = jm_getOperatingSystemInstance_0(OperatingSystemFactory__s_getInstance_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_operatingSystems = OperatingSystems__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_osName = jm_getName_0(l_operatingSystemInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_windowsCommand = jr_concat(jr_concat(jr_concat(jr_str(jls_b29bd0ac97ab5dd4), l_var), jr_str(jls_43ec3e5dee6e706a)), l_val)
        If (jm_compareTo_1__hS(l_osName, jgetf_LINUX(l_operatingSystems)) = 0) Then
            jthrow(Exception__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_indexOf_1__hS(l_osName, jgetf_WINDOWS(l_operatingSystems)) >= 0) Then
            l_process = jm_exec_1__hS(Runtime__s_getRuntime_0(), l_windowsCommand)
            If (jexc <> 0) Then
                Exit
            EndIf
        ElseIf (jm_compareTo_1__hS(l_osName, jgetf_SOLARIS(l_operatingSystems)) = 0) Then
            jthrow(Exception__new_0())
            If (jexc <> 0) Then
                Exit
            EndIf
        Else
            jthrow(Exception__new_0())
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OSERROR(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(RuntimeEnvironmentVariables__uget_logUtil(this), jgetf_EXCEPTION(RuntimeEnvironmentVariables__uget_commonStrings(this)), this, jr_str(jls_04c376b7fdbc88bf), l_e)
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
; jstr jls_007fbc850202e475 "getTempDir()"
; jstr jls_04c376b7fdbc88bf "setVariable()"
; jstr jls_0b46720a14b051e3 "user.home"
; jstr jls_23d614263166ca48 "java.library.path"
; jstr jls_43ec3e5dee6e706a "="
; jstr jls_64cf13a666c09982 "java.class.path"
; jstr jls_656bd07d1160596b "updateLibraryPath()"
; jstr jls_7048547f254b8054 "user.dir"
; jstr jls_712109514c51d857 "get()"
; jstr jls_72fe8961e9cad6df "java.io.tmpdir"
; jstr jls_853ae90f0351324b ":"
; jstr jls_9a75a3bf1f38569e "getUserDir()"
; jstr jls_b29bd0ac97ab5dd4 "cmd.exe /c set"
; jstr jls_c550c84804a3e785 "getClassPath()"
; jstr jls_dc1969cf39876422 "getLibraryPath()"
; jstr jls_e01e80b77d854d9c "java.java.home"
; jstr jls_ff035a1dd7655da1 "env"
; jstr jls_fff9ca7b297b7abc "getUserHome()"

