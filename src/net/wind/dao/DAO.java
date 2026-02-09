package net.wind.dao;

import java.sql.SQLException;
import java.util.List;
import java.util.Set;

/**
 *定义数据库的数据层操作标准
 * @author Chris Winston
 * @param <K> 要操作的数据表的主键类型
 * @param <V> 要操作的VO类型
 */
public interface DAO<K,V> {
    /**
     * 数据的增加操作,执行的是INSERT语句
     * @param vo 包含了要增加数据的信息
     * @return 如果数据增加成功返回true,否则返回false
     * @throws NullPointerException,SQLException 如果数据库没有连接,则出现NullPointerException,如果SQL语句错误爆出SQLException
     */
    boolean doCreate(V vo) throws NullPointerException, SQLException;

    /**
     * 数据的修改操作,执行的是UPDATE语句,本次的修改会根据ID将所有数据进行变更
     * @param vo 包含了要修改行的信息
     * @return 数据修改成功返回true,否则返回false
     * @throws NullPointerException,SQLException 如果数据库没有连接,则出现NullPointerException,如果SQL语句错误爆出SQLException
     */
    boolean doUpdate(V vo) throws NullPointerException, SQLException;

    /**
     * 数据的删除操作,需要在执行前根据删除的编号,拼凑出SQL语句
     * @param ids 删除vo中的行编号
     * @return 删除的行数
     * @throws NullPointerException,SQLException 如果数据库没有连接,则出现NullPointerException,如果SQL语句错误爆出SQLException
     */
    int doRemove(Set<K> ids) throws NullPointerException, SQLException;

    /**
     * 根据编号查询出表一行的完整信息,并且将返回结果填充到VO类对象之中
     * @param id 要查询的行编号
     * @return 如果查询到则将类容以VO对象的形式返回,否则返回null
     * @throws NullPointerException,SQLException 如果数据库没有连接,则出现NullPointerException,如果SQL语句错误爆出SQLException
     */
    V findByID(K id) throws NullPointerException, SQLException;

    /**
     * 查询数据表中的全部数据,每行数据通过VO类包装,而后通过List保存多个返回结果
     * @return 返回经VO包装的指定编号的行,若没有则返回null
     * @throws NullPointerException,SQLException 如果数据库没有连接,则出现NullPointerException,如果SQL语句错误爆出SQLException
     */
    List<V> findAll() throws NullPointerException, SQLException;

    /**
     * 分页进行数据表的模糊查询操作,每行数据通过VO类包装,而后通过List保存多个返回结果
     * @param column 要模糊查询的数据列
     * @param keyWord 要进行查询的关键字
     * @param currentPage 当前所在页
     * @param lineSize 每页显示的数据行数
     * @return 全部的查询数据行,如果没有数据返回则集合长度为0
     * @throws NullPointerException,SQLException 如果数据库没有连接,则出现NullPointerException,如果SQL语句错误爆出SQLException
     */
    List<V> findAllSplit(String column,String keyWord,Integer currentPage,Integer lineSize) throws NullPointerException, SQLException;

    /**
     * 使用COUNT()函数统计数据表中符合查询要求的数据量
     * @param column 要进行模糊查询的数据列
     * @param keyWord 要进行查询的关键字
     * @return 返回COUNT()的统计结果,如果没有数据满足,则返回的类容为0
     * @throws NullPointerException,SQLException 如果数据库没有连接,则出现NullPointerException,如果SQL语句错误爆出SQLException
     */
    Integer getAllCount(String column,String keyWord) throws NullPointerException, SQLException;
}
