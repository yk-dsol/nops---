package jp.co.ntt_f.ops.client.common.transitioncontrol;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 * <p>[概 要] 起動先画面クラスの起動状態を管理するクラスの集合です。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/06/15 CWK2-0048 PT2対応。</p>
 * <p>Copyright(c) 2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 2006/06/15 和泉 龍 初版
 */
final class StatManageGroup {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: StatManageGroup.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 遷移先画面クラス名です。
     */
    private final String name;

    /**
     * 遷移元画面クラスをkey、IStatManageをvalueに持つMap。
     */
    private final Map statManageMap = new HashMap();

    /**
     * 登録されたIStatManageの種類を保持するSet。
     * IStatManageの種類をkey、そのインスタンスをvalueに持つMap。
     */
    private final Map statManageKindMap = new HashMap();

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param toCLClassName 遷移先画面クラス名
     */
    StatManageGroup(String toCLClassName) {
        name = toCLClassName;
    }

    /**
     * <p>[概 要] 遷移元画面クラスに対応するIStatManageを取得する。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fromCL 遷移元画面クラス
     * @return 遷移元画面クラスに対応するIStatManage
     */
    IStatManage get(Class fromCL) {
        return (IStatManage)statManageMap.get(fromCL);
    }

    /**
     * <p>[概 要] 遷移元画面クラスにIStatManageを対応づける。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param fromCL 遷移元画面クラス
     * @param statManageClass 対応づけるIStatManageのClass
     */
    void set(Class fromCL, Class statManageClass) {
        // 同一種類のIStatManageが登録済みか確認する。
        IStatManage  statManage = (IStatManage)statManageKindMap.get(statManageClass);
        if (statManage == null) {
            // 無い場合、生成する。
            try {
                statManage = (IStatManage)InstanceCreator.newInstance(
                        IStatManage.class, statManageClass.getName());
            } catch (TransitionException e) {
                throw new IllegalInitialDataException(e);
            }
        }

        statManageMap.put(fromCL, statManage);
        statManageKindMap.put(statManageClass, statManage);
    }

    /**
     * <p>[概 要] 文字列表現を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 文字列表現
     */
    public String toString() {
        Object sep = System.getProperty("line.separator");
        StringBuffer sb =  new StringBuffer();
        sb.append(sep);
        sb.append("  ToCLName : ").append(name);
        sb.append(sep);
        sb.append("      FromCLName , IStatManage");
        Iterator it = statManageMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry)it.next();
            sb.append(sep);
            sb.append("      ");
            sb.append(entry.getKey());
            sb.append(" , ");
            sb.append(entry.getValue());
        }
        sb.append(sep);
        return sb.toString();
    }
}

/*
 * $Log: StatManageGroup.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */