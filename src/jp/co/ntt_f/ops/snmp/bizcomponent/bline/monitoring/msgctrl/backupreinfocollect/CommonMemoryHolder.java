package jp.co.ntt_f.ops.snmp.bizcomponent.bline.monitoring.msgctrl.backupreinfocollect;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;

/**
 * <p>[概 要] 共有メモリを管理するクラスです。</p>
 * <p>[詳 細] (以下を参照)</p>
 * <ol type="1">
 * <li>簡易ＲＥＩＤ、ＯＩＤと CommonMemoryInfo との関連を保有します。</li>
 * <li>簡易ＲＥＩＤ と CommonMemorySotiInfo との関連を保有します。</li>
 * </ol>
 * <p>[備 考] 特にありません。</p>
 * <p>[同 期] スレッドセーフ - このクラスのインスタンスは可変ですが、
 *            全てのメソッドが複数のスレッドから並行して使用できるよう
 *            十分な内部での同期を含んでいます。外部での同期は必要ありません。</p>
 * <p>[環 境] JavaSE8, Raspberry 1.4.1</p>
 * <p>[履 歴] 2006/04/11 CWK2-0005 SP 対応。<br>
 *            2017/09/25 CWIII-0127 SIバグ修正。</p>
 * <p>Copyright(c) 2005,2017 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 兼子 英明
 * @author 2006/04/11 伴 宏瑛 CWK2-0005 SP バグ修正
 * @author 2017/09/25 陳 ろ CWIII-0127 SIバグ修正
 */
public final class CommonMemoryHolder implements Cloneable {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommonMemoryHolder.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * 共有メモリのトランザクションを管理するためのキーです。
     */
    private static final String COM_MEMORY_KEY = "BKREComMemKey";

    /**
     * このクラスの唯一のインスタンスです。
     */
    private static CommonMemoryHolder instance = new CommonMemoryHolder();

    /**
     * 簡易ＲＥＩＤ、ＯＩＤと MureCommonInfo との関連を保有するマップです。
     */
    private HashMap primaryMap;

    /**
     * 簡易ＲＥＩＤ と CommonMemorySotiInfo との関連を保有するマップです。
     */
    private HashMap secondaryMap;

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス化を禁止します。</p>
     */
    private CommonMemoryHolder() {
        primaryMap = new HashMap();
        secondaryMap = new HashMap();
    }

    /**
     * <p>[概 要] このクラスのインスタンスを返します。</p>
     * <p>[詳 細] このクラスのインスタンスはこのメソッドでのみ取得可能です。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context コンテキスト
     * @return このクラスのインスタンス
     */
    public static CommonMemoryHolder getInstance(BusinessComponentContext context) {

        // コンテキストより共有メモリ管理クラスのインスタンスを取得します。
        Object commem = context.get(COM_MEMORY_KEY);

        // コンテキストより取得できた場合、同じインスタンスを返します。
        if (commem != null) {
            return (CommonMemoryHolder)commem;
        }

        // 現在の内部で保持しているインスタンスをコンテキストに保存します。
        context.put(COM_MEMORY_KEY, instance);

        return instance;
    }

    /**
     * <p>[概 要] 簡易ＲＥＩＤ、ＯＩＤに関連付けられている CommonMemoryInfo を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] MureCommonInfo が存在しない場合は null を返します。</p>
     * @param kannireId 簡易ＲＥＩＤ
     * @param oid ＯＩＤ
     * @return 簡易ＲＥＩＤ、ＯＩＤに関連付けられている CommonMemoryInfo オブジェクト
     */
    public synchronized CommonMemoryInfo get(String kannireId, String oid) {

        // 簡易ＲＥＩＤ単位のマップからＯＩＤ単位のマップを取得します。
        Map innerMap = (Map)primaryMap.get(kannireId);

        // ＯＩＤ単位のマップが無い場合はnullを返却します。
        if (innerMap == null) {
            return null;
        }

        // ＯＩＤ単位のマップからCommonMemoryInfoを取得します。
        return (CommonMemoryInfo)innerMap.get(oid);
    }

    /**
     * <p>[概 要] 簡易ＲＥＩＤに関連付けられている CommonMemorySotiInfo を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] MureCommonInfo が存在しない場合は null を返します。</p>
     * <p>[履 歴] 2017/09/25 CWIII-0127 SIバグ修正。</p>
     * @param kannireId 簡易ＲＥＩＤ
     * @param opcSbtCd 東西OPC識別CD
     * @return 簡易ＲＥＩＤに関連付けられている CommonMemorySotiInfo オブジェクト
     */
    // CWIII-0127 SI 修正開始
    //public synchronized CommonMemorySotiInfo get(String kannireId) {

        //// 簡易ＲＥＩＤ単位のマップからCommonMemorySotiInfoを取得します。
        //CommonMemorySotiInfo commem = (CommonMemorySotiInfo)secondaryMap.get(kannireId);

        //return commem;
    //}
    public synchronized CommonMemorySotiInfo get(String kannireId, Integer opcSbtCd) {

        // 東西OPC単位のマップから簡易ＲＥＩＤ単位のマップを取得します。
        HashMap innerMap = (HashMap) secondaryMap.get(opcSbtCd);

        // 簡易ＲＥＩＤ単位のマップが無い場合はnullを返却します。
        if (innerMap == null) {
            return null;
        }

        // 簡易ＲＥＩＤ単位のマップからCommonMemorySotiInfoを取得します。
        CommonMemorySotiInfo commem = (CommonMemorySotiInfo) innerMap.get(kannireId);

        return commem;
    }
    // CWIII-0127 SI 修正終了

    /**
     * <p>[概 要] 簡易ＲＥＩＤ、ＯＩＤと CommonMemoryInfo とを関連付けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param kannireId 簡易ＲＥＩＤ
     * @param oid ＯＩＤ
     * @param commeminfo 簡易ＲＥＩＤ、ＯＩＤに関連付ける CommonMemoryInfo オブジェクト
     * @return 簡易ＲＥＩＤ、ＯＩＤに関連付けられていた CommonMemoryInfo オブジェクト
     */
    synchronized CommonMemoryInfo put(
        String kannireId, String oid,
        CommonMemoryInfo commeminfo
    ) {

        // 簡易ＲＥＩＤ単位のマップよりＯＩＤ単位のマップを取得します。
        Map innerMap = (Map)primaryMap.get(kannireId);

        // ＯＩＤ単位のマップが無い場合は新規作成します。
        if (innerMap == null) {
            innerMap = new HashMap();
            primaryMap.put(kannireId, innerMap);
        }

        // ＯＩＤ単位のマップにCommonMemoryInfoを関連付けます。
        return (CommonMemoryInfo)innerMap.put(oid, commeminfo);
    }

    /**
     * <p>[概 要] 簡易ＲＥＩＤと CommonMemorySotiInfo とを関連付けます。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[履 歴] 2017/09/25 CWIII-0127 SIバグ修正。</p>
     * @param kannireId 簡易ＲＥＩＤ
     * @param opcSbtCd 東西OPC識別CD
     * @param commStat 簡易ＲＥＩＤに関連付ける CommonMemorySotiInfo オブジェクト
     * @return 簡易ＲＥＩＤに関連付けられていた CommonMemorySotiInfo オブジェクト
     */
    // CWIII-0127 SI 修正開始
    //// CWK2-0005 SP 修正開始
    ////synchronized CommonMemorySotiInfo put(
    //public synchronized CommonMemorySotiInfo put(
    //// CWK2-0005 SP 修正終了
        //String kannireId,
        //CommonMemorySotiInfo commStat
    //) {

        //CommonMemorySotiInfo oldInfo
            //= (CommonMemorySotiInfo)secondaryMap.put(kannireId, commStat);

        //return oldInfo;
    //}
    public synchronized CommonMemorySotiInfo put(String kannireId, Integer opcSbtCd,
            CommonMemorySotiInfo commStat) {

        // 東西OPC単位のマップより簡易ＲＥＩＤ単位のマップを取得します。
        HashMap innerMap = (HashMap) secondaryMap.get(opcSbtCd);

        // 簡易ＲＥＩＤ単位のマップが無い場合は新規作成します。
        if (innerMap == null) {
            innerMap = new HashMap();
            secondaryMap.put(opcSbtCd, innerMap);
        }
        CommonMemorySotiInfo oldInfo =
                (CommonMemorySotiInfo) innerMap.put(kannireId, commStat);

        return oldInfo;
    }
    // CWIII-0127 SI 修正終了

    /**
     * <p>[概 要] 共有メモリで保持している全ての簡易ＲＥＩＤのSetを返します。</p>
     * <p>[詳 細] このメソッドで取得されるSetはディープコピーである点に注意してください。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/09/25 CWIII-0127 SIバグ修正。</p>
     * @param opcSbtCd 東西OPC識別CD
     * @return 簡易ＲＥＩＤのSet（ただし、ディープコピーである。）
     */
    // CWIII-0127 SI 修正開始
    //public synchronized Set getKannireIdSet() {
        //return new HashSet(secondaryMap.keySet());
    //}
    public synchronized Set getKannireIdSet(Integer opcSbtCd) {

        // 東西OPC単位のマップより簡易ＲＥＩＤ単位のマップを取得します。
        HashMap innerMap = (HashMap) secondaryMap.get(opcSbtCd);

        // 簡易ＲＥＩＤ単位のマップが無い場合は空のHashSetを返却します。
        if (innerMap == null) {
            return new HashSet();
        }

        return new HashSet(innerMap.keySet());
    }
    // CWIII-0127 SI 修正終了

    /**
     * <p>[概 要] 共有メモリで保持している簡易ＲＥＩＤとの関連付けを削除します。</p>
     * <p>[詳 細] このメソッドによって削除された結果は、
     *            他のスレッドで処理中の共有メモリに影響を及ぼしません。
     *            更新に即時性が無い点に注意してください。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/09/25 CWIII-0127 SIバグ修正。</p>
     * @param kannireIdSet 簡易ＲＥＩＤのSet
     * @param opcSbtCd 東西OPC識別CD
     */
    // CWIII-0127 SI 修正行
    //public synchronized void removeKannireId(Set kannireIdSet) {
    public synchronized void removeKannireId(Set kannireIdSet, Integer opcSbtCd) {

        // 保持しているマップのコピーを作成します。
        HashMap newPrimaryMap = (HashMap)primaryMap.clone();
        HashMap newSecondaryMap = (HashMap)secondaryMap.clone();

        // CWIII-0127 SI 追加開始
        // 東西OPC単位のマップより簡易ＲＥＩＤ単位のマップを取得します。
        HashMap innerMap = (HashMap) newSecondaryMap.get(opcSbtCd);

        // 簡易ＲＥＩＤ単位のマップがある場合は削除処理を行います。
        if (innerMap != null) {
        // CWIII-0127 SI 追加終了

            Iterator iter = kannireIdSet.iterator();

            while (iter.hasNext()) {

                Object obj = iter.next();

                // 簡易ＲＥＩＤ単位のマップよりＯＩＤ単位のマップを削除します。
                newPrimaryMap.remove(obj);
                // CWIII-0127 SI 修正行
                //newSecondaryMap.remove(obj);
                innerMap.remove(obj);

            }
        // CWIII-0127 SI 追加開始
            newSecondaryMap.put(opcSbtCd, innerMap);
        }
        // CWIII-0127 SI 追加終了

        // CommonMemoryHolderのインスタンスコピーを作成します。
        CommonMemoryHolder newInstance;
        try {
            newInstance = (CommonMemoryHolder)instance.clone();
        } catch (CloneNotSupportedException ex) {
            // 自身のクローンの作成に失敗する事はありえない。
            throw new Error("wrong");
        }

        newInstance.primaryMap = newPrimaryMap;
        newInstance.secondaryMap = newSecondaryMap;

        instance = newInstance;
    }

    /**
     * <p>[概 要] 共有メモリで保持している簡易ＲＥＩＤとの関連付けを削除します。</p>
     * <p>[詳 細] このメソッドによって削除された結果は、
     *            他のスレッドで処理中の共有メモリに影響を及ぼしません。
     *            更新に即時性が無い点に注意してください。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] 2017/09/25 CWIII-0127 SIバグ修正。</p>
     * @param kannireId 簡易ＲＥＩＤ
     * @param opcSbtCd 東西OPC識別CD
     */
    // CWIII-0127 SI 修正行
    //public synchronized void removeKannireId(String kannireId) {
    public synchronized void removeKannireId(String kannireId, Integer opcSbtCd) {

        // 保持しているマップのコピーを作成します。
        HashMap newPrimaryMap = (HashMap)primaryMap.clone();
        HashMap newSecondaryMap = (HashMap)secondaryMap.clone();

        // CWIII-0127 SI 追加開始
        // 東西OPC単位のマップより簡易ＲＥＩＤ単位のマップを取得します。
        HashMap innerMap = (HashMap) newSecondaryMap.get(opcSbtCd);

        // 簡易ＲＥＩＤ単位のマップがある場合は削除処理を行います。
        if (innerMap != null) {
        // CWIII-0127 SI 追加終了

            // 簡易ＲＥＩＤ単位のマップよりＯＩＤ単位のマップを削除します。
            newPrimaryMap.remove(kannireId);
            // CWIII-0127 SI 修正行
            //newSecondaryMap.remove(kannireId);
            innerMap.remove(kannireId);

        // CWIII-0127 SI 追加開始
            newSecondaryMap.put(opcSbtCd, innerMap);
        }
        // CWIII-0127 SI 追加終了

        // CommonMemoryHolderのインスタンスコピーを作成します。
        CommonMemoryHolder newInstance;
        try {
            newInstance = (CommonMemoryHolder)instance.clone();
        } catch (CloneNotSupportedException ex) {
            // 自身のクローンの作成に失敗する事はありえない。
            throw new Error("wrong");
        }

        newInstance.primaryMap = newPrimaryMap;
        newInstance.secondaryMap = newSecondaryMap;

        instance = newInstance;
    }

    /**
     * <p>[概 要] 共有メモリの内容を全て削除します。</p>
     * <p>[詳 細] 内部的にはCommonMemoryHolderのインスタンスを新たに作成し、
     *            差し替えを行っています。
     * <p>[備 考] 特にありません。</p>
     */
    public synchronized void clearMemory() {
        // CommonMemoryHolderのインスタンスを作成し、差し替えます。
        instance = new CommonMemoryHolder();
    }

}

/*
 * $Log: CommonMemoryHolder.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
