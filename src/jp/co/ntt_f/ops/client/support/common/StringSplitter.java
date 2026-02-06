package jp.co.ntt_f.ops.client.support.common;

import java.util.ArrayList;
import java.util.List;
// // CWK2-0152PT2 削除行
//import java.util.StringTokenizer;

/**
 * <p>[概 要] 文字列を分割する機能を提供します。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/06/13 CWK2-0152PT2 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 遠藤 充浩
 * @author 2006/06/13 西村 正英 CWK2-0152PT2 対応
 */
public final class StringSplitter {

    /**
     * 履歴情報格納変数です。
     */
    public static final String rcsid = "$Id: StringSplitter.java,v 1.1.1.1 2017/04/26 10:02:12 cvs Exp $";

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 外部からのインスタンス化を禁止します。</p>
     */
    private StringSplitter() { }

   /**
     * <p>[概 要] 指定されたバイト数で文字列を分割します。</p>
     * <p>[詳 細] ・分割バイト数が2バイト未満だった場合は空のString配列を返します。
     *            ・分割箇所が2バイト文字の中間であった場合は、その手前で区切ります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param source 対象文字列
     * @param splitByteSize 文字列を分割するバイト数
     * @return 対象文字列を分割した文字列配列
     */
    public static String[] split(String source, int splitByteSize) {
        return split(source, splitByteSize, null);
    }

    /**
     * <p>[概 要] 指定されたバイト数で文字列を分割します。</p>
     * <p>[詳 細] ・分割バイト数が2バイト未満だった場合は空のString配列を返します。
     *            ・分割箇所が2バイト文字の中間であった場合は、その手前で区切ります。</p>
     * <p>[備 考] 特にありません。</p>
     * @param source 対象文字列
     * @param splitByteSize 文字列を分割するバイト数
     * @param delimiter 区切り文字列を指定（改行は'\n\r'を指定）
     * @return 対象文字列を分割した文字列配列
     */
    public static String[] split(String source, int splitByteSize, String delimiter) {

        if (splitByteSize >= 2 && source != null) {


            // 分割完了後の文字列格納用リスト
            List splitAfter = new ArrayList();

            /*
             * 指定区切り文字による文字列分割を行なう。
             */
            List delimiterSplit = new ArrayList(getSplitString(source, delimiter));

            /*
             * 区切り文字によって分割された文字列を
             * バイト数による区切りでさらに分割する。
             */
            for (int i = 0; i < delimiterSplit.size(); i++) {
                splitAfter.addAll(getSplitString((String)delimiterSplit.get(i), splitByteSize));
            }

            return listToArray(splitAfter);

        } else {
            // 分割バイト数が0だった場合は空のString配列を返す。
            return new String[0];
        }
    }

    /**
     * <p>[概 要] List内のStringをString配列に変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param source Stringを格納したList
     * @return String配列
     */
    private static String[] listToArray(List source) {

        // 返却用文字列配列
        String[] strAryReturn = new String[source.size()];

        // リストから配列にコピー
        for (int i = 0; i < source.size(); i++) {
            strAryReturn[i] = (String)source.get(i);
        }
        return strAryReturn;
    }

    /**
     * <p>[概 要] String配列をListに変換します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * <p>[履 歴] CWK2-0152PT2 対応により削除。</p>
     * @param source String配列
     * @return Stringが格納されたList
     */
//    private static List arrayToList(String[] source) {
//
//        // 返却用リスト
//        List lstReturn = new ArrayList();
//
//        // リストから配列にコピー
//        for (int i = 0; i < source.length; i++) {
//            lstReturn.add(source[i]);
//        }
//        return lstReturn;
//    }

    /**
     * <p>[概 要] 指定されたdelimiterによって分割されたsourceをListとして返します。</p>
     * <p>[詳 細] 分割後の文字列にはdelimiterは含まれません<br>
     * delimiterがnullや""だった場合は分割を実行せずsourceを戻り値とします。</p>
     * <p>[備 考] 特にありません。</p>
     * @param source 分割対象のString
     * @param delimiter 区切り文字
     * @return 分割後の文字列
     */
    private static List getSplitString(String source, String delimiter) {

        // 分割後の文字列格納リスト（return用）
        List splitAfter = new ArrayList();

        if (delimiter != null && !delimiter.equals("")) {

            // CWK2-0152PT2 修正開始
//            //分割文字列に区切り文字列があるか判断
//            StringTokenizer tokens = new StringTokenizer(source, delimiter, false);
//            while (tokens.hasMoreTokens()) {
//                //分割が完了した文字列をリストに格納
//                splitAfter.add(tokens.nextToken());
//            }
            String[] temp = source.split("\n", -1);
            for (int i = 0; i < temp.length; i++) {
                splitAfter.add(temp[i]);
            }
            // CWK2-0152PT2 修正完了

        } else {
            splitAfter.add(source);
        }
        return splitAfter;
    }

    /**
     * <p>[概 要] 指定されたsizeによって分割されたsourceをListとして返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param strSource 分割対象のString
     * @param size 分割バイト数
     * @return 分割後の文字列
     */
    // CWK2-0152PT2 修正開始
//    private static List getSplitString(String strSource, final int size) {
    private static List getSplitString(String strSource, int size) {
    // CWK2-0152PT2 修正終了

        // 分割後の文字列格納リスト（return用）
        List splitAfter = new ArrayList();

        // CWK2-0152PT2 削除開始
//        // 対象文字列をbyte配列化
//        byte[] byteSource = strSource.getBytes();
        // CWK2-0152PT2 削除終了

        // コピーする要素のサイズ
        int copySize = size;

        // sourceから分割文字列を取り出した事によって残った文字列
        String backlog = strSource;

        // 文字列が指定バイト数で分割できなくなるまで繰り返す。
        while (backlog.getBytes().length > copySize) {

            // 指定バイト数で分割した後のbyteを格納する変数
            // CWK2-0152PT2 修正開始
//            byte[] byteSplitAfter = new byte[byteSource.length];
            byte[] byteSplitAfter = new byte[copySize];
            // CWK2-0152PT2 修正終了

            // バイト配列配列をコピー
            System.arraycopy(backlog.getBytes(), 0, byteSplitAfter, 0, copySize);

            // コピーされたバイトをもとにStringを作成
            // CWK2-0152PT2 修正開始
//            String partString = new String(byteSplitAfter).trim();
            String partString = new String(byteSplitAfter);
            // CWK2-0152PT2 修正終了

            // 全角文字の途中で分割されていた場合
            // ※正常な箇所でコピーされたいた場合はbacklogはpartStringで始まっている
            if (!backlog.startsWith(partString)) {
                // コピーサイズを1バイト減らして、再度コピーを実行する。
                copySize--;
                continue;
            }

            // 分割が完了した部分までを切り取り、後半の文字列を取得
            backlog = getBackWardString(backlog, copySize);
            // コピーサイズを初期値に戻す
            copySize = size;

            //分割が完了した文字列をリストに格納
            splitAfter.add(partString);
        }

        //最終要素はそのままリストに追加
        splitAfter.add(backlog);

        return splitAfter;
    }

    /**
     * <p>[概 要] sourceの先頭からbyteSize数分削除し、後半の文字列を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param source 対象文字列
     * @param byteSize 切り取りバイト数
     * @return 削除後を分割した文字列配列
     */
    private static String getBackWardString(String source, int byteSize) {

        byte[] byteSource = source.getBytes();
        // CWK2-0152PT2 修正開始
//        byte[] work = new byte[byteSource.length];
//        System.arraycopy(byteSource, byteSize, work, 0, byteSource.length - byteSize);
//
//        return new String(work).trim();
        int length = byteSource.length - byteSize;
        byte[] work = new byte[length];
        System.arraycopy(byteSource, byteSize, work, 0, length);

        return new String(work);
        // CWK2-0152PT2 修正終了
    }
}

/*
 * $Log: StringSplitter.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:12  cvs
 *
 *
 */
