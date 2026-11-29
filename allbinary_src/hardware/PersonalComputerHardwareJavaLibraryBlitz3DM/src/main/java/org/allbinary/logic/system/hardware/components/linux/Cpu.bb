; jpackage org.allbinary.logic.system.hardware.components.linux
; jclass Cpu extends Object implements CpuInterface HardwareComponentInterface
; jfield Cpu logUtil commonStrings CPUFILE cpuHashMap
Global Cpu__sinit% = 0
Function Cpu__clinit%()
    If (Cpu__sinit <> 0) Then
        Return 0
    EndIf
    Cpu__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function Cpu__initFields%(this%)
    Cpu__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Cpu__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Cpu__uset_CPUFILE(this, jr_str(jls_ee80120156184d3c))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Cpu__init_1%(this%, p_filePath%)
    Local l_filePath%
    l_filePath = p_filePath
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Cpu__initFields(this)
    jm_init_1__hS(this, l_filePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Cpu__new_1%(p_filePath%)
    Local this%
    Cpu__clinit()
    this = jnew(jcid_Cpu, jsize_Cpu)
    Cpu__init_1(this, p_filePath)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Cpu__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Cpu__initFields(this)
    jm_init_1__hS(this, Cpu__uget_CPUFILE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Cpu__new_0%()
    Local this%
    Cpu__clinit()
    this = jnew(jcid_Cpu, jsize_Cpu)
    Cpu__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function Cpu__m_init_1__pS%(this%, p_filePath%)
    Local l_filePath%, l_lineNumberReader%, jt_0%, l_e%
    l_filePath = p_filePath
    l_lineNumberReader = 0
    Repeat
        jm_init_2__hOS(this, l_lineNumberReader, l_filePath)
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
        If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
            jm_put_4__hSOSU(Cpu__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_4537a749b8984484)), jm_toString_0(this))), this, jgetf_CONSTRUCTOR(Cpu__uget_commonStrings(this)), l_e)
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
Function Cpu__m_init_2__pOS%(this%, p_lineNumberReader%, p_filePath%)
    Local l_lineNumberReader%, l_filePath%, l_fileReader%, l_fileVector%, l_file%, l_nextLine%
    Local l_index%, l_key%, l_valueIndex%, l_value%, jsave_N89439%
    l_lineNumberReader = p_lineNumberReader
    l_filePath = p_filePath
    Repeat
        l_fileReader = FileReader__new_1(l_filePath)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_lineNumberReader = LineNumberReader__new_1(l_fileReader)
        If (jexc <> 0) Then
            Exit
        EndIf
        Cpu__uset_cpuHashMap(this, jm_createHashMap_0(StdUtil__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (l_lineNumberReader = 0) Then
            l_fileVector = jm_search_2__hSU(SubDirectory__s_getInstance_0(), l_filePath, AbFile__s_createAbFile_1__hS(jgetf_PATH_START(FilePathData__s_getInstance_0())))
            If (jexc <> 0) Then
                Exit
            EndIf
            If (jm_contains_1__hU(LogConfigTypes__sget_LOGGING(), jgetf_OS(LogConfigTypeFactory__s_getInstance_0())) <> 0) Then
                jm_putF_3__hSOS(Cpu__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_f335a32727e1163b)), jm_size_0(l_fileVector))), this, jgetf_CONSTRUCTOR(Cpu__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
            If (jm_isEmpty_0(l_fileVector) = 0) Then
                l_file = jm_get_1__hI(l_fileVector, 0)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_lineNumberReader = LineNumberReader__new_1(FileReader__new_1(jm_getPath_0(l_file)))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        EndIf
        If (l_lineNumberReader <> 0) Then
            l_nextLine = jm_readLine_0(l_lineNumberReader)
            If (jexc <> 0) Then
                Exit
            EndIf
            While (l_nextLine <> 0)
                l_index = String__m_indexOfChar_1(l_nextLine, 58)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (l_index >= 0) Then
                    l_key = jm_substring_2__hII(l_nextLine, 0, l_index)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_valueIndex = (l_index + 1)
                    l_value = jm_substring_2__hII(l_nextLine, l_valueIndex, jm_length_0(l_nextLine))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If (jm_indexOf_1__hS(l_key, jm_toString_0(CpuInfo__sget_PROCESSOR())) >= 0) Then
                        jm_put_2__hUS(Cpu__uget_cpuHashMap(this), CpuInfo__sget_PROCESSOR(), l_value)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    If (jm_indexOf_1__hS(l_key, jm_toString_0(CpuInfo__sget_VENDORID())) >= 0) Then
                        jm_put_2__hUS(Cpu__uget_cpuHashMap(this), CpuInfo__sget_VENDORID(), l_value)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    If (jm_indexOf_1__hS(l_key, jm_toString_0(CpuInfo__sget_CPUFAMILY())) >= 0) Then
                        jm_put_2__hUS(Cpu__uget_cpuHashMap(this), CpuInfo__sget_CPUFAMILY(), l_value)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    If (jm_indexOf_1__hS(l_key, jm_toString_0(CpuInfo__sget_MODEL())) >= 0) Then
                        jm_put_2__hUS(Cpu__uget_cpuHashMap(this), CpuInfo__sget_MODEL(), l_value)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    If (jm_indexOf_1__hS(l_key, jm_toString_0(CpuInfo__sget_MODELNAME())) >= 0) Then
                        jm_put_2__hUS(Cpu__uget_cpuHashMap(this), CpuInfo__sget_MODELNAME(), l_value)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    If (jm_indexOf_1__hS(l_key, jm_toString_0(CpuInfo__sget_STEPPING())) >= 0) Then
                        jm_put_2__hUS(Cpu__uget_cpuHashMap(this), CpuInfo__sget_STEPPING(), l_value)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    If (jm_indexOf_1__hS(l_key, jm_toString_0(CpuInfo__sget_CPUMHZ())) >= 0) Then
                        jm_put_2__hUS(Cpu__uget_cpuHashMap(this), CpuInfo__sget_CPUMHZ(), l_value)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                    If (jm_indexOf_1__hS(l_key, jm_toString_0(CpuInfo__sget_CACHESIZE())) >= 0) Then
                        jm_put_2__hUS(Cpu__uget_cpuHashMap(this), CpuInfo__sget_CACHESIZE(), l_value)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                    EndIf
                EndIf
                l_nextLine = jm_readLine_0(l_lineNumberReader)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Wend
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jsave_N89439 = jexc
    jexc = 0
    If (l_lineNumberReader <> 0) Then
        jm_close_0(l_lineNumberReader)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N89439
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function Cpu__m_getProcessor_0%(this%)
    Return jm_get_1__hU(Cpu__uget_cpuHashMap(this), CpuInfo__sget_PROCESSOR())
    Return 0
    Return 0
End Function
Function Cpu__m_getVendorId_0%(this%)
    Return jm_get_1__hU(Cpu__uget_cpuHashMap(this), CpuInfo__sget_VENDORID())
    Return 0
    Return 0
End Function
Function Cpu__m_getCpuFamily_0%(this%)
    Return jm_get_1__hU(Cpu__uget_cpuHashMap(this), CpuInfo__sget_CPUFAMILY())
    Return 0
    Return 0
End Function
Function Cpu__m_getModel_0%(this%)
    Return jm_get_1__hU(Cpu__uget_cpuHashMap(this), CpuInfo__sget_MODEL())
    Return 0
    Return 0
End Function
Function Cpu__m_getModelName_0%(this%)
    Return jm_get_1__hU(Cpu__uget_cpuHashMap(this), CpuInfo__sget_MODELNAME())
    Return 0
    Return 0
End Function
Function Cpu__m_getStepping_0%(this%)
    Return jm_get_1__hU(Cpu__uget_cpuHashMap(this), CpuInfo__sget_STEPPING())
    Return 0
    Return 0
End Function
Function Cpu__m_getCpuSpeed_0%(this%)
    Return jm_get_1__hU(Cpu__uget_cpuHashMap(this), CpuInfo__sget_CPUMHZ())
    Return 0
    Return 0
End Function
Function Cpu__m_getCacheSize_0%(this%)
    Return jm_get_1__hU(Cpu__uget_cpuHashMap(this), CpuInfo__sget_CACHESIZE())
    Return 0
    Return 0
End Function
Function Cpu__m_compareTo_1__pO%(this%, p_cpuInterface%)
    Local l_cpuInterface%
    l_cpuInterface = p_cpuInterface
    Return 1
    Return 0
    Return 0
End Function
Function Cpu__m_compareTo_1__pO%(this%, p_componentInterface%)
    Local l_componentInterface%
    l_componentInterface = p_componentInterface
    Return 1
    Return 0
    Return 0
End Function
Function Cpu__m_toString_0%(this%)
    Local l_commonLabels%, l_commonSeps%, l_stringMaker%
    l_commonLabels = CommonLabels__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_stringMaker = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jm_toString_0(CpuInfo__sget_PROCESSOR())), jgetf_COLON_SEP(l_commonLabels)), jr_strOf(jm_getProcessor_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringMaker, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jm_toString_0(CpuInfo__sget_VENDORID())), jgetf_COLON_SEP(l_commonLabels)), jr_strOf(jm_getVendorId_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringMaker, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jm_toString_0(CpuInfo__sget_CPUFAMILY())), jgetf_COLON_SEP(l_commonLabels)), jr_strOf(jm_getCpuFamily_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringMaker, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jm_toString_0(CpuInfo__sget_MODEL())), jgetf_COLON_SEP(l_commonLabels)), jr_strOf(jm_getModel_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringMaker, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jm_toString_0(CpuInfo__sget_MODELNAME())), jgetf_COLON_SEP(l_commonLabels)), jr_strOf(jm_getModelName_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringMaker, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jm_toString_0(CpuInfo__sget_STEPPING())), jgetf_COLON_SEP(l_commonLabels)), jr_strOf(jm_getStepping_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringMaker, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jm_toString_0(CpuInfo__sget_CPUMHZ())), jgetf_COLON_SEP(l_commonLabels)), jr_strOf(jm_getCpuSpeed_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringMaker, jgetf_NEW_LINE(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1(jm_append_1__hS(jm_append_1__hS(l_stringMaker, jm_toString_0(CpuInfo__sget_CACHESIZE())), jgetf_COLON_SEP(l_commonLabels)), jr_strOf(jm_getCacheSize_0(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringMaker)
    Return 0
    Return 0
End Function
; jstr jls_4537a749b8984484 "Cpu Data: "
; jstr jls_ee80120156184d3c "/proc/cpuinfo"
; jstr jls_f335a32727e1163b "Cpu File BasicArrayList Size: "

